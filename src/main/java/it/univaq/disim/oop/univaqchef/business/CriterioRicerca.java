package it.univaq.disim.oop.univaqchef.business;

import java.util.Set;

import it.univaq.disim.oop.univaqchef.domain.Allergene;
import it.univaq.disim.oop.univaqchef.domain.CategoriaPiatto;
import it.univaq.disim.oop.univaqchef.domain.Difficolta;
import it.univaq.disim.oop.univaqchef.domain.Ingrediente;
import it.univaq.disim.oop.univaqchef.domain.Ricetta;

// Criterio per filtrare le ricette del ricettario. (Interfaccia funzionale)

@FunctionalInterface
public interface CriterioRicerca {

	/**
	 * @param ricetta ricetta da controllare
	 * @return stato di validità della ricetta
	 */
	boolean verifica(Ricetta ricetta);

	/**
	 * Per più criteri
	 * @param secondo criterio
	 * @return criterio combinato
	 */
	default CriterioRicerca e(CriterioRicerca altro) {
		return r -> verifica(r) && altro.verifica(r);
	}

	// Accetta tutte le ricette
	static CriterioRicerca tutte() {
		return r -> true;
	}

	// per Titolo o per Descrizione
	static CriterioRicerca perTesto(String testo) {
		return r -> r.corrisponde(testo);
	}

	static CriterioRicerca perCategoria(CategoriaPiatto categoria) {
		return r -> r.getCategoria() == categoria;
	}

	static CriterioRicerca perDifficolta(Difficolta difficolta) {
		return r -> r.getDifficolta() == difficolta;
	}

	static CriterioRicerca tempoMassimo(int minuti) {
		return r -> r.getTempoPreparazione() <= minuti;
	}

	static CriterioRicerca conIngrediente(Ingrediente ingrediente) {
		return r -> r.contiene(ingrediente);
	}

	static CriterioRicerca senzaAllergeni(Set<Allergene> allergeni) {
		return r -> {
			for (Allergene allergene : allergeni) {
				if (r.getAllergeni().contains(allergene)) {
					return false;
				}
			}
			return true;
		};
	}

	//passa gli estremi in cui deve essere contenuto
	static CriterioRicerca rangeCalorico(double minimo, double massimo) {
		return r -> r.getCaloriePerPorzione() >= minimo && r.getCaloriePerPorzione() <= massimo;
	}
}
