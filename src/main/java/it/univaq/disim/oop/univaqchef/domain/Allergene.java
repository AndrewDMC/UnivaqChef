package it.univaq.disim.oop.univaqchef.domain;

/**
 * I 14 allergeni da dichiarare secondo il Regolamento UE 1169/2011.
 */
public enum Allergene {

	GLUTINE("Glutine"),
	CROSTACEI("Crostacei"),
	UOVA("Uova"),
	PESCE("Pesce"),
	ARACHIDI("Arachidi"),
	SOIA("Soia"),
	LATTOSIO("Lattosio"),
	FRUTTA_A_GUSCIO("Frutta a guscio"),
	SEDANO("Sedano"),
	SENAPE("Senape"),
	SESAMO("Sesamo"),
	SOLFITI("Solfiti"),
	LUPINI("Lupini"),
	MOLLUSCHI("Molluschi");

	private final String etichetta;

	private Allergene(String etichetta) {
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
