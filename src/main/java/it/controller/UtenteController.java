package it.controller;

import it.dto.UtenteDto;
import it.service.UtenteService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Objects;


@RestController

@RequestMapping("/utente")
@CrossOrigin(origins = "http://localhost:4200")
public class UtenteController extends AbstractController<UtenteDto> {


	private final UtenteService utenteService;

	public UtenteController(UtenteService utenteService) {

		super(utenteService);

		this.utenteService = utenteService;
	}

//Puoi cercare solo nella tua email
	@GetMapping("/email")
	@PreAuthorize("#email == authentication.name")
	public ResponseEntity<UtenteDto> getByEmail(
			@RequestParam("email") String email
	) throws Exception {

		return ResponseEntity.ok(
				utenteService.findByEmail(email)
		);
	}


	@PutMapping("/{idUtente}/telefono")
	@PreAuthorize("isAuthenticated()")
	public ResponseEntity<UtenteDto> cambiaTelefono(
			@PathVariable Integer idUtente,
			@RequestParam("telefono") String telefono,
			Authentication authentication
	) throws Exception {
		isAdminLogged(idUtente, authentication);

		return ResponseEntity.ok(
				utenteService.cambioCell(
						idUtente,
						telefono
				)
		);
	}


	@PutMapping("/{idUtente}/email")
	@PreAuthorize("isAuthenticated()")
	public ResponseEntity<UtenteDto> cambiaEmail(
			@PathVariable Integer idUtente,
			@RequestParam("email") String email
	) throws Exception {

		return ResponseEntity.ok(
				utenteService.cambioEmail(
						idUtente,
						email
				)
		);
	}


	@PutMapping("/{id}/promuovi")
	@PreAuthorize("hasRole('ADMIN') or hasRole('ROOT')")
	public ResponseEntity<UtenteDto> promuoviAdAdmin(
			@PathVariable Integer id
	) throws Exception {

		return ResponseEntity.ok(
				utenteService.upgradeToAdmin(id)
		);
	}

	//controlla che l'id richiesto e quello di chi ha fatto il login?

	private void isAdminLogged(Integer id ,Authentication authentication)throws Exception{
		UtenteDto io = utenteService.findByEmail(authentication.getName());
		if (!Objects.equals(io.getId(), id)) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN);
		}

	}
}

