
package it.model;

import it.enumerated.RuoloEnum;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(
		name = "utente",
		schema = "sportivo"
)
public class Utente implements UserDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_utente")
	private Integer id;


	@Column(name = "nome")
	private String nome;


	@Column(name = "cognome")
	private String cognome;


	@Column(name = "email", nullable = false, unique = true)
	private String email;


	@Column(name = "password", nullable = false)
	private String password;


	@Column(name = "telefono")
	private String telefono;


	@Column(name = "data_registrazione")
	private LocalDateTime dataRegistrazione;

//EnumType.STRING è importante: salva il nome del ruolo e non la posizione
	@Column(name = "ruolo", nullable = false)
	@Enumerated(EnumType.STRING)
	private RuoloEnum ruolo = RuoloEnum.UTENTE;


	@OneToMany(
			mappedBy = "utenteCreato",
			cascade = CascadeType.ALL,
			orphanRemoval = true
	)
	private List<Prenotazione> listaPrenotazioni =
			new ArrayList<>();


	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {

		return List.of(
				new SimpleGrantedAuthority(
						"ROLE_" + ruolo.name()
				)
		);
	}

	@Override
	public String getUsername() {

		return email;
	}

	@Override
	public String getPassword() {

		return password;
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}
}

