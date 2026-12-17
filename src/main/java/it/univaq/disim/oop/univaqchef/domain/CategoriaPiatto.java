package it.univaq.disim.oop.univaqchef.domain;

/**
 * Portata a cui appartiene una ricetta.
 */
public enum CategoriaPiatto {

	ANTIPASTO("Antipasto"),
	PRIMO("Primo"),
	SECONDO("Secondo"),
	CONTORNO("Contorno"),
	DOLCE("Dolce"),
	BEVANDA("Bevanda"),
	SNACK("Snack");

	private final String etichetta;

	private CategoriaPiatto(String etichetta) {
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
