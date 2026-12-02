package modules.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javafx.scene.control.Label;
import modules.model.Spaceship;

public class CosmicApp extends Application {
    Spaceship spaceship = new Spaceship("Nebula",9000,
            800,50,44,400);
    Label label = new Label("Надпись");
    Button button = new Button("Кнопка");
    @Override
    public void start(Stage stage){
        VBox vBox = new VBox(10,label,button);
        Scene scene = new Scene(vBox,400,200);
        stage.setScene(scene);
        stage.setTitle("Моё первое приложение!");
        button.setOnAction(event -> {
            label.setText("Новый текст");
        });
        stage.show();
    }
    public static void main(String[] args){
        launch(args);
    }
}
