package it.univaq.disim.oop.univaqchef.domain;

import java.time.LocalDate;
import java.util.Set;

/**
 * Ingrediente a lunga conservazione (farina, sale, pasta secca...).
 */
public class IngredienteNonDeperibile extends Ingrediente {

	public IngredienteNonDeperibile() {
	}

	public IngredienteNonDeperibile(String nome, UnitaMisura unitaMisura, double caloriePerUnita,
			CategoriaMerceologica categoria, OrigineAlimentare origine, Set<Allergene> allergeni) {
		super(nome, unitaMisura, caloriePerUnita, categoria, origine, allergeni);
	}

	/** Un ingrediente non deperibile è sempre utilizzabile. */
	@Override
	public boolean isUtilizzabile(LocalDate oggi) {
		return true;
	}
}
