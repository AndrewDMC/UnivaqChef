package it.univaq.disim.oop.univaqchef.domain;

/**
 * Unità di misura di un ingrediente. Le calorie di un ingrediente sono
 * espresse per <em>una</em> unità di questa misura.
 */
public enum UnitaMisura {

	GRAMMI("Grammi", "g"),
	MILLILITRI("Millilitri", "ml"),
	UNITA("Unità", "pz"),
	CUCCHIAI("Cucchiai", "cucchiai"),
	CUCCHIAINI("Cucchiaini", "cucchiaini");

	private final String etichetta;
	private final String simbolo;

	private UnitaMisura(String etichetta, String simbolo) {
		this.etichetta = etichetta;
		this.simbolo = simbolo;
	}

	public String getEtichetta() {
		return etichetta;
	}

	/** @return simbolo breve da mostrare accanto alla quantità (es. "g") */
	public String getSimbolo() {
		return simbolo;
	}

	@Override
	public String toString() {
		return etichetta;
	}
}
