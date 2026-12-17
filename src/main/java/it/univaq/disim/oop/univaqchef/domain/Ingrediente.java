package it.univaq.disim.oop.univaqchef.domain;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Ingrediente del catalogo.
 * <p>
 * È la radice della gerarchia di ereditarietà del progetto: le sottoclassi
 * {@link IngredienteDeperibile} e {@link IngredienteNonDeperibile} decidono in
 * modo diverso se l'ingrediente è ancora utilizzabile. I service chiamano
 * {@link #isUtilizzabile(LocalDate)} senza sapere di che sottoclasse si tratta
 * (decide il tipo dinamico dell'oggetto, senza {@code instanceof}).
 * <p>
 * Due ingredienti sono uguali se hanno lo stesso id: serve perché gli ingredienti
 * sono elementi di {@code Set}, chiavi di {@code Map} e chiavi di {@code groupingBy}.
 */
public abstract class Ingrediente implements Identificabile, Filtrabile {

	private Integer id;
	private String nome;
	private UnitaMisura unitaMisura;
	private double caloriePerUnita;
	private CategoriaMerceologica categoria;
	private OrigineAlimentare origine;
	private Set<Allergene> allergeni = new HashSet<>();

	protected Ingrediente() {
	}

	protected Ingrediente(String nome, UnitaMisura unitaMisura, double caloriePerUnita,
			CategoriaMerceologica categoria, OrigineAlimentare origine, Set<Allergene> allergeni) {
		this.nome = nome;
		this.unitaMisura = unitaMisura;
		this.caloriePerUnita = caloriePerUnita;
		this.categoria = categoria;
		this.origine = origine;
		setAllergeni(allergeni);
	}

	/**
	 * Indica se l'ingrediente si può ancora usare nella data indicata.
	 *
	 * @param oggi data di riferimento (di solito {@code LocalDate.now()})
	 * @return {@code true} se l'ingrediente è utilizzabile
	 */
	public abstract boolean isUtilizzabile(LocalDate oggi);

	@Override
	public boolean corrisponde(String testo) {
		if (testo == null || testo.isBlank()) {
			return true;
		}
		return nome != null && nome.toLowerCase().contains(testo.trim().toLowerCase());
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

	public UnitaMisura getUnitaMisura() {
		return unitaMisura;
	}

	public void setUnitaMisura(UnitaMisura unitaMisura) {
		this.unitaMisura = unitaMisura;
	}

	/** @return kcal per una unità di misura (es. per un grammo) */
	public double getCaloriePerUnita() {
		return caloriePerUnita;
	}

	public void setCaloriePerUnita(double caloriePerUnita) {
		this.caloriePerUnita = caloriePerUnita;
	}

	public CategoriaMerceologica getCategoria() {
		return categoria;
	}

	public void setCategoria(CategoriaMerceologica categoria) {
		this.categoria = categoria;
	}

	public OrigineAlimentare getOrigine() {
		return origine;
	}

	public void setOrigine(OrigineAlimentare origine) {
		this.origine = origine;
	}

	public Set<Allergene> getAllergeni() {
		return allergeni;
	}

	/** Copia gli allergeni in un nuovo insieme; {@code null} equivale a nessun allergene. */
	public void setAllergeni(Set<Allergene> allergeni) {
		this.allergeni = allergeni == null ? new HashSet<>() : new HashSet<>(allergeni);
	}

	/*
	 * Il parametro è Object: con equals(Ingrediente) sarebbe un overload e le
	 * collezioni continuerebbero a chiamare equals(Object) di Object.
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Ingrediente)) {
			return false;
		}
		Ingrediente altro = (Ingrediente) obj;
		return id != null && id.equals(altro.id);
	}

	@Override
	public int hashCode() {
		return Objects.hashCode(id);
	}

	/** Restituisce il nome, così le ComboBox e le ListView mostrano direttamente l'ingrediente. */
	@Override
	public String toString() {
		return nome;
	}
}
