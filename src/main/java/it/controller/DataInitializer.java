package it.controller;

import it.enumerated.RuoloEnum;
import it.enumerated.StatoDisponibilita;
import it.model.Campo;
import it.model.Utente;
import it.model.DisponibilitaCampo;
import it.repository.CampoRepository;
import it.repository.DisponibilitaCampoRepository;
import it.repository.UtenteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

	private final UtenteRepository utenteRepository;
	private final CampoRepository campoRepository;
	private final DisponibilitaCampoRepository disponibilitaRepository;

	private final PasswordEncoder passwordEncoder;


	@Override
	public void run(String... args) {

		// ==========================================
		// UTENTI
		// ==========================================

		creaAdmin();
		creaUtenti();


		// ==========================================
		// CAMPI
		// ==========================================

		Campo padel = creaCampo(
				"Padel",
				"Padel",
				BigDecimal.valueOf(25.00)

		);

		Campo tennis = creaCampo(
				"Tennis",
				"Tennis",
				BigDecimal.valueOf(20.00)

		);

		Campo calcio5 = creaCampo(
				"Calcio a 5",
				"Calcio a 5",
				BigDecimal.valueOf(50.00)

		);

		Campo basket = creaCampo(
				"Basket",
				"Basket",
				BigDecimal.valueOf(35.00)

		);

		Campo calcio11 = creaCampo(
				"Calcio a 11",
				"Calcio a 11",
				BigDecimal.valueOf(100.00)

		);


		// ==========================================
		// DISPONIBILITÀ
		// ==========================================

		creaDisponibilita(padel);
		creaDisponibilita(tennis);
		creaDisponibilita(calcio5);
		creaDisponibilita(basket);
		creaDisponibilita(calcio11);


		System.out.println(
				"=============================================="
		);

		System.out.println(
				"DATABASE INIZIALIZZATO CORRETTAMENTE"
		);

		System.out.println(
				"Admin, utenti, campi e disponibilità creati."
		);

		System.out.println(
				"=============================================="
		);
	}


	// =========================================================
	// ADMIN
	// =========================================================

	private void creaAdmin() {

		String email = "pignatiello.nicol@gmail.it";

		if (utenteRepository.findByEmail(email).isPresent()) {
			return;
		}

		Utente admin = new Utente();

		admin.setNome("Nicola");
		admin.setCognome("Pignatone");
		admin.setEmail(email);

		admin.setPassword(
				passwordEncoder.encode("Admin123!")
		);

		admin.setTelefono("3331234567");

		admin.setDataRegistrazione(
				LocalDateTime.now()
		);

		admin.setRuolo(
				RuoloEnum.ADMIN
		);

		utenteRepository.save(admin);
	}


	// =========================================================
	// UTENTI
	// =========================================================

	private void creaUtenti() {

		creaUtente(
				"Mario",
				"Rossi",
				"mario.rossi@gmail.com",
				"3332345111"
		);

		creaUtente(
				"Luca",
				"Bianchi",
				"luca.bianchi@gmail.com",
				"3332231722"
		);

		creaUtente(
				"Francesco",
				"Verdi",
				"francesco.verdi@gmail.com",
				"32789098533"
		);

		creaUtente(
				"Giuseppe",
				"Esposito",
				"giuseppe.esposito@gmail.com",
				"3334562144"
		);

		creaUtente(
				"Andrea",
				"Romano",
				"andrea.romano@gmail.com",
				"3335589155"
		);
	}


	private Utente creaUtente(
			String nome,
			String cognome,
			String email,
			String telefono
	) {

		if (utenteRepository.findByEmail(email).isPresent()) {
			return utenteRepository
					.findByEmail(email)
					.get();
		}

		Utente utente = new Utente();

		utente.setNome(nome);
		utente.setCognome(cognome);
		utente.setEmail(email);

		utente.setPassword(
				passwordEncoder.encode("Pass7777!")
		);

		utente.setTelefono(telefono);

		utente.setRuolo(
				RuoloEnum.UTENTE
		);

		utente.setDataRegistrazione(
				LocalDateTime.now()
		);

		return utenteRepository.save(utente);
	}


	// =========================================================
	// CAMPI
	// =========================================================

	private Campo creaCampo(
			String nome,
			String tipologia,
			BigDecimal prezzo
	) {

		Campo campo = new Campo();

		campo.setNome(nome);
		campo.setTipologia(tipologia);
		campo.setPrezzo(prezzo);
		campo.setCoperto(true);

		return campoRepository.save(campo);
	}

	private void creaDisponibilita(Campo campo) {


		LocalDate oggi = LocalDate.now();

		for (int giorno = 1; giorno <= 60; giorno++) {

			LocalDate data = oggi.plusDays(giorno);

			for (int ora = 9; ora < 21; ora++) {

				LocalDateTime inizio =
						data.atTime(ora, 0);

				LocalDateTime fine =
						data.atTime(ora + 1, 0);


				DisponibilitaCampo disponibilita =
						new DisponibilitaCampo();

				disponibilita.setCampo(campo);

				disponibilita.setData(
						data.atStartOfDay()
				);

				disponibilita.setOraInizio(
						inizio
				);

				disponibilita.setOraFine(

						fine
				);


				disponibilita.setStatoDisponibilita(
						StatoDisponibilita.DISPONIBILE
				);

				disponibilitaRepository.save(
						disponibilita
				);
			}
		}
	}
}