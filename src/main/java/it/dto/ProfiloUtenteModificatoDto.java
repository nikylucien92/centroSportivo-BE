package it.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProfiloUtenteModificatoDto {
	private Integer id;
	private String nome;
	private String cognome;
	private String email;
	private String telefono;

}
