package it.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

//Nessuno dei due (AccountModificatoDto) ha id o ruolo: l'id arriva dall'URL
// e il ruolo lo decide il controller, così chi chiama non può assegnarsi un ruolo.

@Data
public class AccountDto {
	@NotBlank @Email
	private String email;

	@NotBlank @Size(min = 8)
	private String password;
	private String nome;
	private String cognome;
	private String telefono;
}
