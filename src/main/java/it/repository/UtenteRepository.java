package it.repository;

import it.enumerated.RuoloEnum;
import it.model.Utente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UtenteRepository extends JpaRepository<Utente,Integer> {

    Optional<Utente> findByEmail(String email);

    Optional<Utente> findByNome(String nome);
	boolean existsByEmail(String email);
	List<Utente> findByRuolo(RuoloEnum ruolo);
}
