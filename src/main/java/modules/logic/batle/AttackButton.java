package modules.logic.batle;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import modules.exceptions.InvalidShipActionException;
import modules.model.Spaceship;

public class AttackButton {
    public void getBattle(Button attackButton, Spaceship spaceship, Spaceship evilShip, Label label){
        attackButton.setOnAction(event -> {
            try{
                spaceship.attack(evilShip);
                label.setText(evilShip.getStatus());
            }catch(InvalidShipActionException error){
                label.setText(error.getMessage());
            }
        });
    }
}
