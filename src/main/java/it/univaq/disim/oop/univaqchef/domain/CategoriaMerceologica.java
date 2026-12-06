package it.univaq.disim.oop.univaqchef.domain;

/**
 * Categoria merceologica di un ingrediente, usata per raggruppare la lista della spesa.
 */
public enum CategoriaMerceologica {

	FRUTTA("Frutta"),
	VERDURA("Verdura"),
	CARNE("Carne"),
	PESCE("Pesce"),
	LATTICINI("Latticini"),
	CEREALI("Cereali"),
	SPEZIE("Spezie"),
	ALTRO("Altro");

	private final String etichetta;

	private CategoriaMerceologica(String etichetta) {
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
