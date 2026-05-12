/* Design a JavaFX application that behaves as shown below:
The window should initially display the message: "Click the  button to see a message."
The window must containt the button, the label message must change to: "Thanks for clicking the button!"
The button text must remain "Click Me"
Your GUI must follow these requirements:

1. Create a class that extends Application
2. Use a layout container
3. Place a Label and a Button in the layout
4. Ise an event handler
5. On the button press, update the label text.
6. Show the stage

 */

package LarryTo;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class JavaFXApplication extends Application {

    public void start(Stage primaryStage) {
        // Class extends Application and use a layout container (VBox here)
        VBox root = new VBox(10); // spacing 10px

        // Create Label and Button
        Label messageLabel = new Label("Click the button to see a message.");
        Button clickButton = new Button("Click Me");

        // Use event handler to update label text on button press
        clickButton.setOnAction(event -> {
            messageLabel.setText("Thanks for clicking the button!");
        });

        // Add Label and Button to the layout
        root.getChildren().addAll(messageLabel, clickButton);

        // Show the stage
        Scene scene = new Scene(root, 300, 120);
        primaryStage.setTitle("Click Message");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
