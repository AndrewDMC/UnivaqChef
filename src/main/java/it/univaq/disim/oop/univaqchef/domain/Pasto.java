package it.univaq.disim.oop.univaqchef.domain;

/**
 * Pasto della giornata. L'ordine delle costanti è l'ordine in cui i pasti
 * compaiono nel piano settimanale.
 */
public enum Pasto {

	COLAZIONE("Colazione"),
	PRANZO("Pranzo"),
	CENA("Cena"),
	SPUNTINO("Spuntino");

	private final String etichetta;

	private Pasto(String etichetta) {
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
