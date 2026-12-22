
package it.service;

import it.dto.AccountDto;
import it.dto.AccountModificatoDto;
import it.dto.UtenteDto;
import it.enumerated.RuoloEnum;
import it.mapper.UtenteMapper;
import it.model.Utente;
import it.repository.UtenteRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminService {

	private final UtenteRepository repo;
	private final PasswordEncoder encoder;
	private final UtenteMapper mapper;


	// ==========================================
	// 1. LISTA COMPLETA UTENTI
	// ==========================================

	@Transactional(readOnly = true)
	public List<UtenteDto> listaUtenti() {

		return repo.findAll()
				.stream()
				.map(mapper::toDTOAdmin)
				.collect(Collectors.toList());
	}


	// ==========================================
	// 2. DETTAGLIO UTENTE
	// ==========================================

	@Transactional(readOnly = true)
	public UtenteDto dettaglio(Integer id) {

		return mapper.toDTOAdmin(trova(id));
	}


	// ==========================================
	// 3. RICERCA UTENTE TRAMITE EMAIL
	// ==========================================

	@Transactional(readOnly = true)
	public UtenteDto findByEmail(String email) {

		String emailNormalizzata = normalizzaEmail(email);

		Utente utente = repo.findByEmail(emailNormalizzata)
				.orElseThrow(() ->
						new ResponseStatusException(
								HttpStatus.NOT_FOUND,
								"Utente non trovato"
						)
				);

		return mapper.toDTOAdmin(utente);
	}


	// ==========================================
	// 4. CREA UTENTE
	// ==========================================

	@Transactional
	public UtenteDto creaUtente(AccountDto dto) {

		Utente utente = creaAccount(dto, RuoloEnum.UTENTE);

		return mapper.toDTOAdmin(utente);
	}


	// ==========================================
	// 5. CREA ADMIN
	// ==========================================

	@Transactional
	public UtenteDto creaAdmin(AccountDto dto) {

		Utente utente = creaAccount(dto, RuoloEnum.ADMIN);

		return mapper.toDTOAdmin(utente);
	}


	// ==========================================
	// 6. MODIFICA ACCOUNT
	// ==========================================

	@Transactional
	public UtenteDto modifica(
			Integer id,
			AccountModificatoDto dto) {

		Utente utente = trova(id);

		String emailNormalizzata = normalizzaEmail(dto.getEmail());
		String emailAttuale = normalizzaEmail(utente.getEmail());

		// Controlla la duplicazione solo se l'email cambia
		if (!emailNormalizzata.equals(emailAttuale)) {
			controllaEmail(emailNormalizzata);
		}

		utente.setEmail(emailNormalizzata);
		utente.setNome(dto.getNome().trim());
		utente.setCognome(dto.getCognome().trim());

		// Il telefono può essere omesso o svuotato
		if (dto.getTelefono() != null) {
			String telefono = dto.getTelefono().trim();
			utente.setTelefono(telefono.isEmpty() ? null : telefono);
		}

		// La password viene modificata solo se presente
		if (dto.getPassword() != null
				&& !dto.getPassword().isBlank()) {

			utente.setPassword(
					encoder.encode(dto.getPassword())
			);
		}

		Utente salvato = repo.save(utente);

		return mapper.toDTOAdmin(salvato);
	}


	// ==========================================
	// 7. ELIMINA ACCOUNT
	// ==========================================

	@Transactional
	public void elimina(Integer id) {

		Utente utente = trova(id);

		repo.delete(utente);

		// Le prenotazioni collegate vengono eliminate
		// grazie a CascadeType.ALL e orphanRemoval
		// nella relazione OneToMany dell'entità Utente.
	}


	// ==========================================
	// 8. PROMUOVI UTENTE AD ADMIN
	// ==========================================

	@Transactional
	public UtenteDto promuoviAdAdmin(Integer id) {

		Utente utente = trova(id);

		if (utente.getRuolo() == RuoloEnum.ADMIN) {
			throw new ResponseStatusException(
					HttpStatus.CONFLICT,
					"L'utente è già un amministratore"
			);
		}

		utente.setRuolo(RuoloEnum.ADMIN);

		return mapper.toDTOAdmin(repo.save(utente));
	}


	// ==========================================
	// 9. CREA ACCOUNT CON RUOLO
	// ==========================================

	private Utente creaAccount(
			AccountDto dto,
			RuoloEnum ruolo) {

		String emailNormalizzata = normalizzaEmail(dto.getEmail());

		controllaEmail(emailNormalizzata);

		Utente utente = new Utente();

		utente.setNome(dto.getNome());
		utente.setCognome(dto.getCognome());
		utente.setEmail(emailNormalizzata);

		utente.setPassword(
				encoder.encode(dto.getPassword())
		);

		utente.setTelefono(dto.getTelefono());
		utente.setRuolo(ruolo);
		utente.setDataRegistrazione(LocalDateTime.now());

		return repo.save(utente);
	}


	// ==========================================
	// 10. RECUPERA UTENTE
	// ==========================================

	private Utente trova(Integer id) {

		return repo.findById(id)
				.orElseThrow(() ->
						new ResponseStatusException(
								HttpStatus.NOT_FOUND,
								"Utente non trovato"
						)
				);
	}


	// ==========================================
	// 11. NORMALIZZA EMAIL
	// ==========================================

	private String normalizzaEmail(String email) {

		if (email == null || email.isBlank()) {
			throw new ResponseStatusException(
					HttpStatus.BAD_REQUEST,
					"L'email è obbligatoria"
			);
		}

		return email.trim().toLowerCase(Locale.ROOT);
	}


	// ==========================================
	// 12. CONTROLLA EMAIL DUPLICATA
	// ==========================================

	private void controllaEmail(String emailNormalizzata) {

		if (repo.existsByEmail(emailNormalizzata)) {

			throw new ResponseStatusException(
					HttpStatus.CONFLICT,
					"Email già registrata"
			);
		}
	}
}
