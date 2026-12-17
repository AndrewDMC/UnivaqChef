package it.univaq.disim.oop.univaqchef.domain;

import java.time.LocalDate;
import java.util.Set;

/**
 * Ingrediente con data di scadenza (latte, carne, verdura fresca...).
 */
public class IngredienteDeperibile extends Ingrediente {

	private LocalDate dataScadenza;

	public IngredienteDeperibile() {
	}

	public IngredienteDeperibile(String nome, UnitaMisura unitaMisura, double caloriePerUnita,
			CategoriaMerceologica categoria, OrigineAlimentare origine, Set<Allergene> allergeni,
			LocalDate dataScadenza) {
		super(nome, unitaMisura, caloriePerUnita, categoria, origine, allergeni);
		this.dataScadenza = dataScadenza;
	}

	/**
	 * Un ingrediente deperibile è utilizzabile fino al giorno di scadenza compreso.
	 * Se la data non è indicata lo si considera utilizzabile: l'obbligo della data
	 * è controllato dal service in fase di validazione.
	 */
	@Override
	public boolean isUtilizzabile(LocalDate oggi) {
		return dataScadenza == null || !oggi.isAfter(dataScadenza);
	}

	public LocalDate getDataScadenza() {
		return dataScadenza;
	}

	public void setDataScadenza(LocalDate dataScadenza) {
		this.dataScadenza = dataScadenza;
	}
}
