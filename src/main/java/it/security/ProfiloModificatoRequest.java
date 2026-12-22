package it.security;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfiloModificatoRequest {


	@Size(max = 50, message = "Il nome non può superare 50 caratteri")
	private String nome;

	@Size(max = 50, message = "Il cognome non può superare 50 caratteri")
	private String cognome;

	@Size(max = 20, message = "Il telefono non può superare 20 caratteri")
	private String telefono;

}
