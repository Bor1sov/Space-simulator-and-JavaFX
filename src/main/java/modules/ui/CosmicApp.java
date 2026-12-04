package modules.ui;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import modules.logic.batle.RechangeButton;
import modules.model.Spaceship;
import modules.logic.batle.AttackButton;
import javafx.scene.layout.GridPane;

public class CosmicApp extends Application {
    Spaceship spaceship = new Spaceship("Nebula",9000,
            800,50,44,400);
    Spaceship evilShip = new Spaceship("Titan",9000,
            800,50,44,400);
    Label heroScore = new Label("Счёт героя");
    Label bossScore = new Label("Счёт босса");
    Button heroAttackButton = new Button("Герой атакует врага");
    Button bossAttackButton = new Button("Враг атакует героя");
    Button heroRechengeButton = new Button("Герой перезаряжается");
    Button bossRechengeButton = new Button("Враг перезаряжается");
    AttackButton attackButton = new AttackButton();
    RechangeButton rechangeButton = new RechangeButton();
    @Override
    public void start(Stage stage){
        GridPane gridPane = new GridPane(150.0,100.0);
        gridPane.add(heroScore,0,0);
        gridPane.add(bossScore,3,0);
        gridPane.add(heroAttackButton,0,1);
        gridPane.add(heroRechengeButton,1,1);
        gridPane.add(bossAttackButton,2,1);
        gridPane.add(bossRechengeButton,3,1);
        Scene scene = new Scene(gridPane,900,600);
        stage.setScene(scene);
        stage.setTitle("Космический бой!");
        attackButton.getBattle(heroAttackButton, spaceship, evilShip, bossScore);
        attackButton.getBattle(bossAttackButton,evilShip,spaceship,heroScore);
        rechangeButton.rechange(heroRechengeButton,spaceship,heroScore,150);
        rechangeButton.rechange(bossRechengeButton,evilShip,bossScore,150);
        stage.show();
    }
    public static void main(String[] args){
        launch(args);
    }
}
