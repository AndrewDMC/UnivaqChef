package it.univaq.disim.oop.univaqchef;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/**
 * Punto di ingresso dell'applicazione UnivaqChef.
 * <p>
 * Per ora apre solo una finestra vuota: il caricamento dei dati tramite la factory
 * e l'avvio del {@code ViewDispatcher} verranno aggiunti in M3.
 */
public class UnivaqChefApplication extends Application {

	private static final String TITOLO = "UnivaqChef";

	@Override
	public void start(Stage stage) {
		BorderPane radice = new BorderPane(new Label("UnivaqChef - ricettario e pianificazione pasti"));
		stage.setTitle(TITOLO);
		stage.setScene(new Scene(radice, 1000, 700));
		stage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}
}
