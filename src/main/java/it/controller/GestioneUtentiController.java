
package it.controller;

import it.dto.AccountDto;
import it.dto.AccountModificatoDto;
import it.dto.UtenteDto;
import it.service.AdminService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/utenti")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class GestioneUtentiController {

	private final AdminService service;

	// Recupera tutti gli utenti
	@GetMapping
	public List<UtenteDto> lista() {
		return service.listaUtenti();
	}

	// Recupera il dettaglio di un utente tramite ID
	@GetMapping("/{id}")
	public UtenteDto dettaglio(@PathVariable Integer id) {
		return service.dettaglio(id);
	}

	// Cerca un utente tramite email
	@GetMapping("/email")
	public UtenteDto cercaEmail(@RequestParam String email) {
		return service.findByEmail(email);
	}

	// Crea un nuovo UTENTE
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public UtenteDto creaUtente(
			@Valid @RequestBody AccountDto dto) {

		return service.creaUtente(dto);
	}

	// Crea un nuovo ADMIN
	@PostMapping("/admin")
	@ResponseStatus(HttpStatus.CREATED)
	public UtenteDto creaAdmin(
			@Valid @RequestBody AccountDto dto) {

		return service.creaAdmin(dto);
	}

	// Modifica un account
	@PutMapping("/{id}")
	public UtenteDto modifica(
			@PathVariable Integer id,
			@Valid @RequestBody AccountModificatoDto dto) {

		return service.modifica(id, dto);
	}

	// Elimina un account
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void elimina(@PathVariable Integer id) {
		service.elimina(id);
	}

	// Promuove un UTENTE ad ADMIN
	@PutMapping("/{id}/promuovi")
	public UtenteDto promuovi(@PathVariable Integer id) {
		return service.promuoviAdAdmin(id);
	}
}
