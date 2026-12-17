package it.univaq.disim.oop.univaqchef.domain;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * Lista della spesa generata da un piano settimanale.
 * <p>
 * Il raggruppamento per categoria merceologica non è salvato ma calcolato ogni
 * volta con uno stream: è un dato in meno da tenere allineato.
 */
public class ListaSpesa implements Esportabile {

	private List<VoceListaSpesa> voci = new ArrayList<>();

	public ListaSpesa() {
	}

	public ListaSpesa(List<VoceListaSpesa> voci) {
		setVoci(voci);
	}

	/**
	 * @return le voci raggruppate per categoria, con le categorie nell'ordine
	 *         dell'enum e le voci in ordine alfabetico di ingrediente
	 */
	public Map<CategoriaMerceologica, List<VoceListaSpesa>> getVociPerCategoria() {
		return voci.stream()
				.sorted(Comparator.comparing(v -> v.getIngrediente().getNome()))
				.collect(Collectors.groupingBy(v -> v.getIngrediente().getCategoria(),
						TreeMap::new, Collectors.toList()));
	}

	@Override
	public String getTitoloEsportazione() {
		return "Lista della spesa";
	}

	@Override
	public String[] getIntestazioniEsportazione() {
		return new String[] { "Categoria", "Ingrediente", "Quantità", "Acquistato" };
	}

	@Override
	public List<String[]> getRigheEsportazione() {
		List<String[]> righe = new ArrayList<>();
		getVociPerCategoria().forEach((categoria, vociCategoria) -> {
			for (VoceListaSpesa voce : vociCategoria) {
				Ingrediente ingrediente = voce.getIngrediente();
				righe.add(new String[] { categoria.getEtichetta(), ingrediente.getNome(),
						formattaQuantita(voce.getQuantitaTotale()) + " " + ingrediente.getUnitaMisura().getSimbolo(),
						voce.isAcquistata() ? "sì" : "no" });
			}
		});
		return righe;
	}

	/** Formatta una quantità senza decimali se è intera, altrimenti con un decimale (es. "350", "1,5"). */
	static String formattaQuantita(double quantita) {
		if (quantita == Math.rint(quantita)) {
			return String.format(Locale.ITALIAN, "%.0f", quantita);
		}
		return String.format(Locale.ITALIAN, "%.1f", quantita);
	}

	public List<VoceListaSpesa> getVoci() {
		return voci;
	}

	/** Copia la lista; {@code null} equivale a una lista vuota. */
	public void setVoci(List<VoceListaSpesa> voci) {
		this.voci = voci == null ? new ArrayList<>() : new ArrayList<>(voci);
	}
}
