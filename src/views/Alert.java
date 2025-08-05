package views;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class Alert {

	public static void Display(String localizedMessage, String message) {
		Stage window =new Stage();
		window.initModality(Modality.APPLICATION_MODAL);
		window.setTitle(localizedMessage);
		window.setMinWidth(400);
		window.setMinHeight(200);
		Label text =new Label(message);
		
		window.addEventFilter(KeyEvent.KEY_PRESSED, keyEvent -> {
            window.close();
        });
		
		StackPane mid=new StackPane();
		mid.getChildren().add(text);
		Scene n=new Scene(mid,100,50);
		n.getFill();
		window.setScene(n);
		window.showAndWait();
		
	}

	

}
