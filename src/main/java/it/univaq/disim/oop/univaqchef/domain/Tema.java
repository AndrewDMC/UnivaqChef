package it.univaq.disim.oop.univaqchef.domain;

/**
 * Tema grafico dell'interfaccia. Ogni tema corrisponde a un foglio di stile
 * in {@code src/main/resources/viste}.
 */
public enum Tema {

	CHIARO("Chiaro", "chiaro.css"),
	SCURO("Scuro", "scuro.css");

	private final String etichetta;
	private final String foglioStile;

	private Tema(String etichetta, String foglioStile) {
		this.etichetta = etichetta;
		this.foglioStile = foglioStile;
	}

	public String getEtichetta() {
		return etichetta;
	}

	/** @return nome del file CSS del tema */
	public String getFoglioStile() {
		return foglioStile;
	}

	@Override
	public String toString() {
		return etichetta;
	}
}
