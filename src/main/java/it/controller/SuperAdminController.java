package it.controller;

import it.dto.AccountDto;
import it.dto.AccountModificatoDto;
import it.dto.UtenteDto;
import it.enumerated.RuoloEnum;
import it.service.AdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/admins")
@RequiredArgsConstructor
public class SuperAdminController {
	private final AdminService service;

	@GetMapping
	public List<UtenteDto> lista() {
		return service.lista(RuoloEnum.ADMIN);
	}

	@GetMapping("/{id}")
	public UtenteDto dettaglio(@PathVariable("id") Integer id) {
		return service.dettaglio(id, RuoloEnum.ADMIN);
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public UtenteDto crea(@Valid @RequestBody AccountDto dto) {
		return service.crea(dto, RuoloEnum.ADMIN);
	}

	@PutMapping("/{id}")
	public UtenteDto modifica(@PathVariable("id") Integer id,
	                          @Valid @RequestBody AccountModificatoDto dto) {
		return service.modifica(id, dto, RuoloEnum.ADMIN);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void elimina(@PathVariable("id") Integer id) {
		service.elimina(id, RuoloEnum.ADMIN);
	}

}
