package it.univaq.disim.oop.univaqchef.domain;

/**
 * Association class tra {@link Ricetta} e {@link Ingrediente}: indica quanto di
 * un ingrediente serve in una ricetta, nell'unità di misura dell'ingrediente.
 */
public class IngredienteRicetta {

	private Ingrediente ingrediente;
	private double quantita;

	public IngredienteRicetta() {
	}

	public IngredienteRicetta(Ingrediente ingrediente, double quantita) {
		this.ingrediente = ingrediente;
		this.quantita = quantita;
	}

	/** @return kcal apportate da questa quantità di ingrediente */
	public double getCalorie() {
		return quantita * ingrediente.getCaloriePerUnita();
	}

	public Ingrediente getIngrediente() {
		return ingrediente;
	}

	public void setIngrediente(Ingrediente ingrediente) {
		this.ingrediente = ingrediente;
	}

	public double getQuantita() {
		return quantita;
	}

	public void setQuantita(double quantita) {
		this.quantita = quantita;
	}

	@Override
	public String toString() {
		return ingrediente + " " + quantita + " " + ingrediente.getUnitaMisura().getSimbolo();
	}
}
