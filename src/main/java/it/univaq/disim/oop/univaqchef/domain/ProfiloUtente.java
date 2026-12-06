package it.univaq.disim.oop.univaqchef.domain;

import java.util.HashSet;
import java.util.Set;

/**
 * Preferenze dell'unico utente dell'applicazione (non c'è login): allergeni,
 * dieta, numero di persone per cui si cucina e tema grafico.
 */
public class ProfiloUtente {

	private Set<Allergene> allergeni = new HashSet<>();
	private TipoDieta dieta = TipoDieta.ONNIVORA;
	private int numeroPersone = 1;
	private Tema tema = Tema.CHIARO;

	public ProfiloUtente() {
	}

	public ProfiloUtente(Set<Allergene> allergeni, TipoDieta dieta, int numeroPersone, Tema tema) {
		setAllergeni(allergeni);
		this.dieta = dieta;
		this.numeroPersone = numeroPersone;
		this.tema = tema;
	}

	public Set<Allergene> getAllergeni() {
		return allergeni;
	}

	/** Copia gli allergeni in un nuovo insieme; {@code null} equivale a nessun allergene. */
	public void setAllergeni(Set<Allergene> allergeni) {
		this.allergeni = allergeni == null ? new HashSet<>() : new HashSet<>(allergeni);
	}

	public TipoDieta getDieta() {
		return dieta;
	}

	public void setDieta(TipoDieta dieta) {
		this.dieta = dieta;
	}

	public int getNumeroPersone() {
		return numeroPersone;
	}

	public void setNumeroPersone(int numeroPersone) {
		this.numeroPersone = numeroPersone;
	}

	public Tema getTema() {
		return tema;
	}

	public void setTema(Tema tema) {
		this.tema = tema;
	}
}
