package it.univaq.disim.oop.univaqchef.domain;

/**
 * Una riga della lista della spesa: un ingrediente con la quantità totale da
 * comprare (somma su tutte le ricette del piano) e lo stato "acquistato".
 */
public class VoceListaSpesa {

	private Ingrediente ingrediente;
	private double quantitaTotale;
	private boolean acquistata;

	public VoceListaSpesa() {
	}

	public VoceListaSpesa(Ingrediente ingrediente, double quantitaTotale) {
		this.ingrediente = ingrediente;
		this.quantitaTotale = quantitaTotale;
	}

	public Ingrediente getIngrediente() {
		return ingrediente;
	}

	public void setIngrediente(Ingrediente ingrediente) {
		this.ingrediente = ingrediente;
	}

	public double getQuantitaTotale() {
		return quantitaTotale;
	}

	public void setQuantitaTotale(double quantitaTotale) {
		this.quantitaTotale = quantitaTotale;
	}

	public boolean isAcquistata() {
		return acquistata;
	}

	public void setAcquistata(boolean acquistata) {
		this.acquistata = acquistata;
	}

	@Override
	public String toString() {
		return ingrediente + " " + ListaSpesa.formattaQuantita(quantitaTotale) + " "
				+ ingrediente.getUnitaMisura().getSimbolo();
	}
}
