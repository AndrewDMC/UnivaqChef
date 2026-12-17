package it.univaq.disim.oop.univaqchef.domain;

/**
 * Dieta seguita dall'utente. Una ricetta è compatibile con la dieta se
 * <em>tutti</em> i suoi ingredienti sono ammessi.
 */
public enum TipoDieta {

	ONNIVORA("Onnivora"),
	VEGETARIANA("Vegetariana"),
	VEGANA("Vegana"),
	SENZA_GLUTINE("Senza glutine"),
	SENZA_LATTOSIO("Senza lattosio");

	private final String etichetta;

	private TipoDieta(String etichetta) {
		this.etichetta = etichetta;
	}

	/**
	 * Indica se l'ingrediente è ammesso da questa dieta.
	 *
	 * @param ingrediente ingrediente da controllare
	 * @return {@code true} se l'ingrediente è ammesso
	 */
	public boolean ammette(Ingrediente ingrediente) {
		switch (this) {
		case VEGETARIANA:
			return ingrediente.getOrigine() != OrigineAlimentare.CARNE_O_PESCE;
		case VEGANA:
			return ingrediente.getOrigine() == OrigineAlimentare.VEGETALE;
		case SENZA_GLUTINE:
			return !ingrediente.getAllergeni().contains(Allergene.GLUTINE);
		case SENZA_LATTOSIO:
			return !ingrediente.getAllergeni().contains(Allergene.LATTOSIO);
		case ONNIVORA:
		default:
			return true;
		}
	}

	public String getEtichetta() {
		return etichetta;
	}

	@Override
	public String toString() {
		return etichetta;
	}
}
