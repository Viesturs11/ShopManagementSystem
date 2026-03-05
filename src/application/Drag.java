package application;

import javafx.scene.Node;

public class Drag {

	private Double mouseX;
	private Double mouseY;

	public void makeDraggable(Node node) {
		
		node.setOnMousePressed(event->{
			mouseX = event.getX();
			mouseY = event.getY();
		});
		
		node.setOnMouseDragged(event->{
			node.setLayoutX(event.getSceneX() - mouseX);
			node.setLayoutY(event.getSceneY() - mouseY);			
		});
	}
}
