
package it.service;

import it.dto.AccountModificatoDto;
import it.dto.ProfiloUtenteModificatoDto;
import it.model.Utente;
import it.repository.UtenteRepository;
import it.security.CambioPasswordRequest;
import it.security.ProfiloModificatoRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class UtenteService {

	private final UtenteRepository utenteRepository;
	private final PasswordEncoder passwordEncoder;

	private ProfiloUtenteModificatoDto convertiProfilo(Utente utente) {

		return new ProfiloUtenteModificatoDto(
				utente.getId(),
				utente.getNome(),
				utente.getCognome(),
				utente.getEmail(),
				utente.getTelefono()
		);
	}
	private String validaCampo(String valore, String nomeCampo) {

		String normalizzato = valore.trim();

		if (normalizzato.isEmpty()) {
			throw new ResponseStatusException(
					HttpStatus.BAD_REQUEST,
					nomeCampo + " non può essere vuoto"
			);
		}

		return normalizzato;
	}

	@Transactional(readOnly = true)
	public ProfiloUtenteModificatoDto getProfilo(Integer idUtente) {

		Utente utente = trovaUtente(idUtente);

		return convertiProfilo(utente);
	}

	@Transactional
	public ProfiloUtenteModificatoDto modificaProfilo(
			Integer idUtente,
			ProfiloModificatoRequest dto) {

		Utente utente = trovaUtente(idUtente);

		boolean modificato = false;

		if (dto.getNome() != null) {
			utente.setNome(validaCampo(dto.getNome(), "Nome"));
			modificato = true;
		}

		if (dto.getCognome() != null) {
			utente.setCognome(validaCampo(dto.getCognome(), "Cognome"));
			modificato = true;
		}

		if (dto.getTelefono() != null) {
			utente.setTelefono(validaCampo(dto.getTelefono(), "Telefono"));
			modificato = true;
		}

		if (!modificato) {
			throw new ResponseStatusException(
					HttpStatus.BAD_REQUEST,
					"Non hai specificato nessun dato da modificare"
			);
		}

		Utente salvato = utenteRepository.save(utente);

		return convertiProfilo(salvato);
	}
	@Transactional
	public void cambiaPassword(
			Integer idUtente,
			CambioPasswordRequest dto) {

		Utente utente = trovaUtente(idUtente);

		// Controlla la password attuale
		if (!passwordEncoder.matches(
				dto.getPasswordAttuale(),
				utente.getPassword())) {

			throw new ResponseStatusException(
					HttpStatus.BAD_REQUEST,
					"La password attuale non è corretta"
			);
		}

		// La nuova password deve essere diversa dalla precedente
		if (passwordEncoder.matches(
				dto.getNuovaPassword(),
				utente.getPassword())) {

			throw new ResponseStatusException(
					HttpStatus.BAD_REQUEST,
					"La nuova password deve essere diversa da quella attuale"
			);
		}

		utente.setPassword(
				passwordEncoder.encode(dto.getNuovaPassword())
		);

		utenteRepository.save(utente);
	}

	// Metodo privato di recupero utente
	private Utente trovaUtente(Integer id) {

		return utenteRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND,
						"Utente non trovato"
				));
	}
}
