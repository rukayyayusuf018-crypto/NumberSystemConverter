import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/*Main JavaFX application for number conversion GUI 
provides a GUI for users to convert*/
public class NumberConverterApp extends Application {

        /*Starts the JavaFX GUI application.
    @param stage the primary window
    */
    @Override
    public void start(Stage stage) {
            TextField input = new TextField();
            input.setPromptText("Enter number");

            ComboBox<String> fromBox = new ComboBox<>();
            fromBox.getItems().addAll("Decimal", "Binary", "Octal", "Hexadecimal");

            ComboBox<String> toBox = new ComboBox<>();
            toBox.getItems().addAll("Decimal", "Binary", "Octal", "Hexadecimal");

            Label numberLabel = new Label("Enter Number:");
            Label fromLabel = new Label("From:");
            Label toLabel = new Label("To:");
            Label result = new Label("Result will appear here");

            fromBox.setValue("Decimal");
            toBox.setValue("Binary");

            Button convertBtn = new Button("Convert");
            
            convertBtn.setOnAction(e -> {
                try {
                    String number = input.getText();
                    String from = fromBox.getValue();
                    String to = toBox.getValue();

                    if (!InputValidator.isValid(number, from)) {
                        result.setText("Invalid input for " + from);
                        return;
                    }

                    String resultValue = NumberConverter.convert(number, from, to);
                    result.setText("Result: " + resultValue);

                } catch (Exception ex) {
                    result.setText("Error occurred");

                }
          });

          VBox layout = new VBox(
            10, 
            numberLabel,
            input, 
            fromLabel,
            fromBox, 
            toLabel,
            toBox, 
            convertBtn, 
            result
        );

          Scene scene = new Scene(layout, 300, 250);

          stage.setTitle("Number Converter");
          stage.setScene(scene);
          stage.show();

    

    }

    /*launches the JavaFX application.
    @param args command line arguments */
    public static void main(String[] args){
        launch(args);
    }
}