package it.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

// Modificato , utilizzato infatti nel metodi PUT , di modifica
@Data
public class AccountModificatoDto {

	@NotBlank
	@Email
	private String email;
	@Size(min = 8)
	private String password;
	private String nome;
	private String cognome;
	private String telefono;

}
