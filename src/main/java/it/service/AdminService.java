package it.service;

import it.dto.AccountDto;
import it.dto.AccountModificatoDto;
import it.dto.UtenteDto;
import it.enumerated.RuoloEnum;
import it.mapper.UtenteMapper;
import it.model.Utente;
import it.repository.UtenteRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminService {

	private final UtenteRepository repo;
	private final PasswordEncoder encoder;
	private final UtenteMapper mapper;


	public AdminService(UtenteRepository repo, PasswordEncoder encoder ,UtenteMapper mapper) {
		this.repo = repo;
		this.encoder = encoder;
		this.mapper = mapper;
	}

//gli passiamo un ruolo e ci da una lista du utenti utilizzabile magari dal SUPERADMIN
@Transactional(readOnly = true)
	public List<UtenteDto> lista(RuoloEnum ruolo) {
		System.out.println("entrato nel service del admin che chiama lista");
		return repo.findByRuolo(ruolo).stream()
				.map(mapper::toDTOAdmin)
				.collect(Collectors.toList());
	}

	//passiamo id e ruolo e ci da un unico utente con tutte le sue proprietà

	public UtenteDto dettaglio(Integer id, RuoloEnum ruolo) {
		return mapper.toDTOAdmin(trova(id, ruolo));
	}

	public UtenteDto crea(AccountDto dto, RuoloEnum ruolo) {
		controllaEmail(dto.getEmail());
		Utente u = new Utente();
		u.setEmail(dto.getEmail());
		u.setPassword(encoder.encode(dto.getPassword()));
		u.setNome(dto.getNome());
		u.setCognome(dto.getCognome());
		u.setTelefono(dto.getTelefono());
		u.setRuolo(ruolo);
		u.setDataRegistrazione(LocalDateTime.now());
		return mapper.toDTOAdmin(repo.save(u));
	}

	//modifica e ritorniamo un Account
	public UtenteDto modifica(Integer id, AccountModificatoDto dto, RuoloEnum ruolo) {
		Utente u = trova(id, ruolo);
		if (!u.getEmail().equalsIgnoreCase(dto.getEmail())) {
			controllaEmail(dto.getEmail());
		}
		u.setEmail(dto.getEmail());
		u.setNome(dto.getNome());
		u.setCognome(dto.getCognome());
		u.setTelefono(dto.getTelefono());
		if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
			u.setPassword(encoder.encode(dto.getPassword()));
		}
		return mapper.toDTOAdmin(repo.save(u));
	}

	public void elimina(Integer id, RuoloEnum ruolo) {
		Utente u = trova(id, ruolo);
		try {
			repo.delete(u);
		} catch (DataIntegrityViolationException e) {
			throw new ResponseStatusException(HttpStatus.CONFLICT,
					"Impossibile eliminare: ci sono dati collegati");
		}
	}

	// impedisce di agire su account di un altro ruolo
	private Utente trova(Integer id, RuoloEnum ruolo) {
		return repo.findById(id)
				.filter(u -> u.getRuolo() == ruolo)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Account non trovato"));
	}

	private void controllaEmail(String email) {
		if (repo.existsByEmail(email)) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Email già registrata");
		}
	}

}
