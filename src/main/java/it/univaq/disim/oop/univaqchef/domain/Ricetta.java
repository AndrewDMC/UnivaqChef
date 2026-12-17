package it.univaq.disim.oop.univaqchef.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Ricetta del ricettario.
 * <p>
 * Come chiede la traccia, la ricetta calcola da sola i propri valori nutrizionali
 * a partire dagli ingredienti: le calorie non sono salvate ma ricalcolate ogni volta,
 * così restano corrette anche se cambiano le quantità o le calorie di un ingrediente.
 */
public class Ricetta implements Identificabile, Filtrabile {

	private Integer id;
	private String titolo;
	private String descrizione;
	/** Minuti di preparazione. */
	private int tempoPreparazione;
	/** Minuti di cottura. */
	private int tempoCottura;
	private Difficolta difficolta;
	private int porzioni;
	private CategoriaPiatto categoria;
	/** Valutazione da 1 a 5. */
	private int valutazione;
	private List<IngredienteRicetta> ingredienti = new ArrayList<>();
	private List<PassoPreparazione> passi = new ArrayList<>();

	public Ricetta() {
	}

	public Ricetta(String titolo, String descrizione, int tempoPreparazione, int tempoCottura,
			Difficolta difficolta, int porzioni, CategoriaPiatto categoria, int valutazione) {
		this.titolo = titolo;
		this.descrizione = descrizione;
		this.tempoPreparazione = tempoPreparazione;
		this.tempoCottura = tempoCottura;
		this.difficolta = difficolta;
		this.porzioni = porzioni;
		this.categoria = categoria;
		this.valutazione = valutazione;
	}

	/** @return kcal dell'intera ricetta (tutte le porzioni) */
	public double getCalorieTotali() {
		return ingredienti.stream()
				.mapToDouble(IngredienteRicetta::getCalorie)
				.sum();
	}

	/** @return kcal di una porzione, cioè per una persona; 0 se le porzioni non sono indicate */
	public double getCaloriePerPorzione() {
		return porzioni > 0 ? getCalorieTotali() / porzioni : 0;
	}

	/** @return minuti di preparazione più minuti di cottura */
	public int getTempoTotale() {
		return tempoPreparazione + tempoCottura;
	}

	/** @return unione degli allergeni di tutti gli ingredienti */
	public Set<Allergene> getAllergeni() {
		return ingredienti.stream()
				.flatMap(ir -> ir.getIngrediente().getAllergeni().stream())
				.collect(Collectors.toSet());
	}

	/**
	 * @param ingrediente ingrediente cercato
	 * @return {@code true} se la ricetta usa l'ingrediente
	 */
	public boolean contiene(Ingrediente ingrediente) {
		return ingredienti.stream()
				.anyMatch(ir -> ir.getIngrediente().equals(ingrediente));
	}

	/**
	 * Restituisce una <em>copia</em> della ricetta per un altro numero di porzioni,
	 * con tutte le quantità moltiplicate per {@code porzioni / this.porzioni}
	 * (per esempio da 4 a 6 porzioni il fattore è 1,5). La ricetta originale non cambia.
	 *
	 * @param porzioni nuovo numero di porzioni, maggiore di zero
	 * @return la ricetta scalata
	 * @throws IllegalArgumentException se {@code porzioni} non è positivo o la
	 *                                  ricetta non ha porzioni
	 */
	public Ricetta scala(int porzioni) {
		if (porzioni <= 0 || this.porzioni <= 0) {
			throw new IllegalArgumentException("Il numero di porzioni deve essere maggiore di zero");
		}
		double fattore = (double) porzioni / this.porzioni;

		Ricetta copia = new Ricetta(titolo, descrizione, tempoPreparazione, tempoCottura,
				difficolta, porzioni, categoria, valutazione);
		copia.setId(id);
		copia.setIngredienti(ingredienti.stream()
				.map(ir -> new IngredienteRicetta(ir.getIngrediente(), ir.getQuantita() * fattore))
				.collect(Collectors.toList()));
		copia.setPassi(passi);
		return copia;
	}

	/** Cerca il testo nel titolo e nella descrizione. */
	@Override
	public boolean corrisponde(String testo) {
		if (testo == null || testo.isBlank()) {
			return true;
		}
		String cercato = testo.trim().toLowerCase();
		return (titolo != null && titolo.toLowerCase().contains(cercato))
				|| (descrizione != null && descrizione.toLowerCase().contains(cercato));
	}

	@Override
	public Integer getId() {
		return id;
	}

	@Override
	public void setId(Integer id) {
		this.id = id;
	}

	public String getTitolo() {
		return titolo;
	}

	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}

	public int getTempoPreparazione() {
		return tempoPreparazione;
	}

	public void setTempoPreparazione(int tempoPreparazione) {
		this.tempoPreparazione = tempoPreparazione;
	}

	public int getTempoCottura() {
		return tempoCottura;
	}

	public void setTempoCottura(int tempoCottura) {
		this.tempoCottura = tempoCottura;
	}

	public Difficolta getDifficolta() {
		return difficolta;
	}

	public void setDifficolta(Difficolta difficolta) {
		this.difficolta = difficolta;
	}

	public int getPorzioni() {
		return porzioni;
	}

	public void setPorzioni(int porzioni) {
		this.porzioni = porzioni;
	}

	public CategoriaPiatto getCategoria() {
		return categoria;
	}

	public void setCategoria(CategoriaPiatto categoria) {
		this.categoria = categoria;
	}

	public int getValutazione() {
		return valutazione;
	}

	public void setValutazione(int valutazione) {
		this.valutazione = valutazione;
	}

	public List<IngredienteRicetta> getIngredienti() {
		return ingredienti;
	}

	/** Copia la lista; {@code null} equivale a una lista vuota. */
	public void setIngredienti(List<IngredienteRicetta> ingredienti) {
		this.ingredienti = ingredienti == null ? new ArrayList<>() : new ArrayList<>(ingredienti);
	}

	/** Comodità per costruire una ricetta ingrediente per ingrediente. */
	public void aggiungiIngrediente(Ingrediente ingrediente, double quantita) {
		ingredienti.add(new IngredienteRicetta(ingrediente, quantita));
	}

	public List<PassoPreparazione> getPassi() {
		return passi;
	}

	/** Copia la lista; {@code null} equivale a una lista vuota. */
	public void setPassi(List<PassoPreparazione> passi) {
		this.passi = passi == null ? new ArrayList<>() : new ArrayList<>(passi);
	}

	/** Aggiunge un passo in coda, numerandolo automaticamente. */
	public void aggiungiPasso(String descrizione, Integer tempoStimato) {
		passi.add(new PassoPreparazione(passi.size() + 1, descrizione, tempoStimato));
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Ricetta)) {
			return false;
		}
		Ricetta altra = (Ricetta) obj;
		return id != null && id.equals(altra.id);
	}

	@Override
	public int hashCode() {
		return Objects.hashCode(id);
	}

	/** Restituisce il titolo, così le ComboBox del piano mostrano direttamente la ricetta. */
	@Override
	public String toString() {
		return titolo;
	}
}
