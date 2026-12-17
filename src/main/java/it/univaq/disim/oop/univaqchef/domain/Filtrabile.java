package it.univaq.disim.oop.univaqchef.domain;

/**
 * Oggetto che può essere cercato con un testo libero, in modo uniforme
 * (per esempio dal campo di ricerca di una vista).
 */
public interface Filtrabile {

	/**
	 * Indica se l'oggetto corrisponde al testo cercato. Il confronto ignora
	 * maiuscole e minuscole; un testo nullo o vuoto corrisponde sempre.
	 *
	 * @param testo testo cercato
	 * @return {@code true} se l'oggetto corrisponde
	 */
	boolean corrisponde(String testo);
}
