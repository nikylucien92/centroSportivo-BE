
package it.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

//utilizzato dall'Admin

@Getter
@Setter
public class AccountModificatoDto {

	@NotBlank(message = "L'email è obbligatoria")
	@Email(message = "Inserire un'email valida")
	@Size(max = 100, message = "L'email non può superare 100 caratteri")
	private String email;

	// Facoltativa: viene aggiornata solo se presente
	@Size(min = 8, max = 72,
			message = "La password deve contenere almeno 8 caratteri")
	private String password;

	@NotBlank(message = "Il nome è obbligatorio")
	@Size(max = 50)
	private String nome;

	@NotBlank(message = "Il cognome è obbligatorio")
	@Size(max = 50)
	private String cognome;

	@Size(max = 20)
	private String telefono;
}
