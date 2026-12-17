package it.univaq.disim.oop.univaqchef.domain;

/**
 * Origine di un ingrediente: serve a stabilire se è ammesso da una dieta
 * (vedi {@link TipoDieta#ammette(Ingrediente)}).
 */
public enum OrigineAlimentare {

	VEGETALE("Vegetale"),
	DERIVATO_ANIMALE("Derivato animale"),
	CARNE_O_PESCE("Carne o pesce");

	private final String etichetta;

	private OrigineAlimentare(String etichetta) {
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
