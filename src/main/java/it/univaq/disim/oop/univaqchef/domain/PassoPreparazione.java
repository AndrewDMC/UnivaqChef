package it.univaq.disim.oop.univaqchef.domain;

/**
 * Un passo del procedimento di una ricetta. Esiste solo dentro la sua
 * ricetta (composizione).
 */
public class PassoPreparazione {

	private int numeroOrdine;
	private String descrizione;
	/** Minuti stimati per il passo; {@code null} se non indicati. */
	private Integer tempoStimato;

	public PassoPreparazione() {
	}

	public PassoPreparazione(int numeroOrdine, String descrizione, Integer tempoStimato) {
		this.numeroOrdine = numeroOrdine;
		this.descrizione = descrizione;
		this.tempoStimato = tempoStimato;
	}

	public int getNumeroOrdine() {
		return numeroOrdine;
	}

	public void setNumeroOrdine(int numeroOrdine) {
		this.numeroOrdine = numeroOrdine;
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}

	public Integer getTempoStimato() {
		return tempoStimato;
	}

	public void setTempoStimato(Integer tempoStimato) {
		this.tempoStimato = tempoStimato;
	}

	@Override
	public String toString() {
		return numeroOrdine + ". " + descrizione;
	}
}
