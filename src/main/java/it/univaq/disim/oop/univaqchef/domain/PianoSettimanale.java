package it.univaq.disim.oop.univaqchef.domain;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/**
 * Piano dei pasti di una settimana: per ogni giorno e per ogni pasto, l'elenco
 * delle ricette previste.
 * <p>
 * Le mappe sono {@link TreeMap}: {@link DayOfWeek} e {@link Pasto} sono enum,
 * quindi {@code Comparable} in ordine di dichiarazione, e giorni e pasti
 * restano ordinati (lunedì → domenica, colazione → spuntino).
 * <p>
 * Le calorie del piano sono calcolate <em>per porzione</em>, cioè per una persona.
 */
public class PianoSettimanale implements Identificabile, Esportabile {

	private static final Locale ITALIANO = Locale.ITALIAN;

	private Integer id;
	private String nome;
	private LocalDate dataInizio;
	private Map<DayOfWeek, Map<Pasto, List<Ricetta>>> pasti = new TreeMap<>();

	public PianoSettimanale() {
	}

	public PianoSettimanale(String nome, LocalDate dataInizio) {
		this.nome = nome;
		this.dataInizio = dataInizio;
	}

	/**
	 * @return le ricette della cella (giorno, pasto), in sola lettura; lista vuota
	 *         se la cella è vuota
	 */
	public List<Ricetta> getRicette(DayOfWeek giorno, Pasto pasto) {
		Map<Pasto, List<Ricetta>> pastiGiorno = pasti.get(giorno);
		if (pastiGiorno == null || !pastiGiorno.containsKey(pasto)) {
			return Collections.emptyList();
		}
		return Collections.unmodifiableList(pastiGiorno.get(pasto));
	}

	/** Aggiunge la ricetta alla cella (giorno, pasto), creando la cella se serve. */
	public void aggiungiRicetta(DayOfWeek giorno, Pasto pasto, Ricetta ricetta) {
		pasti.computeIfAbsent(giorno, g -> new TreeMap<>())
				.computeIfAbsent(pasto, p -> new ArrayList<>())
				.add(ricetta);
	}

	/** Rimuove la ricetta dalla cella (giorno, pasto); le celle vuote vengono eliminate. */
	public void rimuoviRicetta(DayOfWeek giorno, Pasto pasto, Ricetta ricetta) {
		Map<Pasto, List<Ricetta>> pastiGiorno = pasti.get(giorno);
		if (pastiGiorno == null || !pastiGiorno.containsKey(pasto)) {
			return;
		}
		List<Ricetta> ricette = pastiGiorno.get(pasto);
		ricette.remove(ricetta);
		if (ricette.isEmpty()) {
			pastiGiorno.remove(pasto);
		}
		if (pastiGiorno.isEmpty()) {
			pasti.remove(giorno);
		}
	}

	/** @return {@code true} se la ricetta compare in almeno una cella del piano */
	public boolean contiene(Ricetta ricetta) {
		return pasti.values().stream()
				.flatMap(pastiGiorno -> pastiGiorno.values().stream())
				.anyMatch(ricette -> ricette.contains(ricetta));
	}

	/** @return kcal per persona di tutti i pasti del giorno */
	public double getCalorieGiorno(DayOfWeek giorno) {
		Map<Pasto, List<Ricetta>> pastiGiorno = pasti.get(giorno);
		if (pastiGiorno == null) {
			return 0;
		}
		return pastiGiorno.values().stream()
				.flatMap(List::stream)
				.mapToDouble(Ricetta::getCaloriePerPorzione)
				.sum();
	}

	/** @return kcal per persona di un pasto, sommate su tutti i giorni della settimana */
	public double getCaloriePasto(Pasto pasto) {
		return pasti.values().stream()
				.filter(pastiGiorno -> pastiGiorno.containsKey(pasto))
				.flatMap(pastiGiorno -> pastiGiorno.get(pasto).stream())
				.mapToDouble(Ricetta::getCaloriePerPorzione)
				.sum();
	}

	/** @return kcal per persona dell'intera settimana */
	public double getCalorieSettimana() {
		return pasti.keySet().stream()
				.mapToDouble(this::getCalorieGiorno)
				.sum();
	}

	@Override
	public String getTitoloEsportazione() {
		return "Piano settimanale: " + nome + (dataInizio != null ? " (dal " + dataInizio + ")" : "");
	}

	@Override
	public String[] getIntestazioniEsportazione() {
		return new String[] { "Giorno", "Pasto", "Ricetta", "Kcal a persona" };
	}

	@Override
	public List<String[]> getRigheEsportazione() {
		List<String[]> righe = new ArrayList<>();
		for (Map.Entry<DayOfWeek, Map<Pasto, List<Ricetta>>> giorno : pasti.entrySet()) {
			String nomeGiorno = giorno.getKey().getDisplayName(TextStyle.FULL, ITALIANO);
			for (Map.Entry<Pasto, List<Ricetta>> pasto : giorno.getValue().entrySet()) {
				for (Ricetta ricetta : pasto.getValue()) {
					righe.add(new String[] { nomeGiorno, pasto.getKey().getEtichetta(), ricetta.getTitolo(),
							String.format(ITALIANO, "%.0f", ricetta.getCaloriePerPorzione()) });
				}
			}
		}
		return righe;
	}

	@Override
	public Integer getId() {
		return id;
	}

	@Override
	public void setId(Integer id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public LocalDate getDataInizio() {
		return dataInizio;
	}

	public void setDataInizio(LocalDate dataInizio) {
		this.dataInizio = dataInizio;
	}

	/**
	 * Restituisce la mappa interna. Per modificare il piano usare
	 * {@link #aggiungiRicetta} e {@link #rimuoviRicetta}.
	 */
	public Map<DayOfWeek, Map<Pasto, List<Ricetta>>> getPasti() {
		return pasti;
	}

	/** Sostituisce il contenuto del piano copiando la mappa in {@code TreeMap}. */
	public void setPasti(Map<DayOfWeek, Map<Pasto, List<Ricetta>>> pasti) {
		this.pasti = new TreeMap<>();
		if (pasti == null) {
			return;
		}
		pasti.forEach((giorno, pastiGiorno) -> pastiGiorno
				.forEach((pasto, ricette) -> ricette.forEach(r -> aggiungiRicetta(giorno, pasto, r))));
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof PianoSettimanale)) {
			return false;
		}
		PianoSettimanale altro = (PianoSettimanale) obj;
		return id != null && id.equals(altro.id);
	}

	@Override
	public int hashCode() {
		return Objects.hashCode(id);
	}

	@Override
	public String toString() {
		return nome;
	}
}
