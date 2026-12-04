package modules.ui;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import modules.model.Spaceship;
import modules.exceptions.InvalidShipActionException;
import modules.logic.batle.AttackButton;

public class CosmicApp extends Application {
    Spaceship spaceship = new Spaceship("Nebula",9000,
            800,50,44,400);
    Spaceship evilShip = new Spaceship("Nebula",9000,
            800,50,44,400);
    Label heroScore = new Label("Надпись");
    Label bossScore = new Label("Счёт босса");
    Button heroAttackButton = new Button("Герой атакует врага");
    Button bossAttackButton = new Button("Враг атакует героя");
    AttackButton attackButton = new AttackButton();
    @Override
    public void start(Stage stage){
        VBox vBox = new VBox(50,heroScore,bossScore,heroAttackButton,bossAttackButton);
        Scene scene = new Scene(vBox,400,200);
        stage.setScene(scene);
        stage.setTitle("Моё первое приложение!");
        attackButton.getBattle(heroAttackButton, spaceship, evilShip, bossScore);
        attackButton.getBattle(bossAttackButton,evilShip,spaceship,heroScore);
        stage.show();
    }
    public static void main(String[] args){
        launch(args);
    }
}
