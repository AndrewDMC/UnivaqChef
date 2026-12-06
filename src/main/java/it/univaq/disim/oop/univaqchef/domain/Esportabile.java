package it.univaq.disim.oop.univaqchef.domain;

import java.util.List;

/**
 * Oggetto che sa descrivere il proprio contenuto come una tabella
 * (titolo, intestazioni, righe), indipendente dal formato di uscita.
 * <p>
 * L'{@code EsportazioneService} usa questi metodi per scrivere il file TXT o CSV
 * senza conoscere la classe concreta.
 */
public interface Esportabile {

	/** @return titolo del documento esportato */
	String getTitoloEsportazione();

	/** @return nomi delle colonne */
	String[] getIntestazioniEsportazione();

	/** @return righe della tabella, ognuna con un valore per colonna */
	List<String[]> getRigheEsportazione();
}
