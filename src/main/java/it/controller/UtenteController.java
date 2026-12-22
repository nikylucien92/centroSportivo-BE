
package it.controller;

import it.dto.ProfiloUtenteModificatoDto;
import it.model.Utente;
import it.security.CambioPasswordRequest;
import it.security.ProfiloModificatoRequest;
import it.service.UtenteService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/utente/profilo")
@RequiredArgsConstructor
@PreAuthorize("hasRole('UTENTE')")
public class UtenteController {


	private final UtenteService utenteService;


	// ==========================================
	// 1. VISUALIZZA IL PROPRIO PROFILO
	// ==========================================

	@GetMapping
	public ProfiloUtenteModificatoDto getProfilo(
			@AuthenticationPrincipal Utente utente) {

		return utenteService.getProfilo(utente.getId());
	}


	// ==========================================
	// 2. MODIFICA NOME, COGNOME E TELEFONO
	// ==========================================

	@PatchMapping
	public ProfiloUtenteModificatoDto modificaProfilo(
			@AuthenticationPrincipal Utente utente,
			@Valid @RequestBody ProfiloModificatoRequest dto) {

		return utenteService.modificaProfilo(
				utente.getId(),
				dto
		);
	}


	// ==========================================
	// 3. CAMBIA PASSWORD
	// ==========================================

	@PutMapping("/password")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void cambiaPassword(
			@AuthenticationPrincipal Utente utente,
			@Valid @RequestBody CambioPasswordRequest dto) {

		utenteService.cambiaPassword(
				utente.getId(),
				dto
		);
	}
}
