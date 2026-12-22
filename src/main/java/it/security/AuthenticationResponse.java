package it.security;

import it.enumerated.RuoloEnum;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthenticationResponse {
    private String token;
	private String nome;
	private Integer idUtente;
	private RuoloEnum ruolo;

}
