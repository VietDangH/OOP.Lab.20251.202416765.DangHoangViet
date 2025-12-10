package hust.soict.dsai.javafx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class PainterController {

    @FXML
    private Pane drawingAreaPane;
    
    private boolean isEraser = true;
    
    @FXML
    void eraseButtonChoosed(ActionEvent event) {
    	isEraser = true;
    }
    
    @FXML
    void penButtonChoosed(ActionEvent event) {
    	isEraser = false;
    }
    
    @FXML
    void clearButtonPressed(ActionEvent event) {
        drawingAreaPane.getChildren().clear();
    }

    @FXML
    void drawingAreaMouseDragged(MouseEvent event) {
    	Color c;
    	if (isEraser) {
    		c = Color.WHITE;
    	}
    	else c = Color.BLACK;
    	
        Circle newCircle = new Circle(event.getX(), event.getY(), 4, c);
        drawingAreaPane.getChildren().add(newCircle); 
    }

}

