package it.security;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CambioPasswordRequest {

	@NotBlank(message = "La password attuale è obbligatoria")
	private String passwordAttuale;

	@NotBlank(message = "La nuova password è obbligatoria")
	@Size(min = 8, max = 72,
			message = "La nuova password deve contenere tra 8 e 72 caratteri")
	private String nuovaPassword;
}
