package it.univaq.disim.oop.univaqchef.domain;

/**
 * Difficoltà di preparazione di una ricetta.
 */
public enum Difficolta {

	FACILE("Facile"),
	MEDIA("Media"),
	DIFFICILE("Difficile");

	private final String etichetta;

	private Difficolta(String etichetta) {
		this.etichetta = etichetta;
	}

	public String getEtichetta() {
		return etichetta;
	}

	@Override
	public String toString() {
		return etichetta;
	}
}
