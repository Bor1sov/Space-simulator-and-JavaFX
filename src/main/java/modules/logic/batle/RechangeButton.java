package modules.logic.batle;

import modules.exceptions.InvalidShipActionException;
import modules.model.Spaceship;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
public class RechangeButton {
    public void rechange(Button rechengeButton, Spaceship spaceship,
                         Label score, int amount){
        rechengeButton.setOnAction(event ->{
            try{
                spaceship.rechargeEnergy(amount);
                score.setText(spaceship.getStatus());
            }
            catch (InvalidShipActionException error){
                score.setText(error.getMessage());
            }
        });
    }
}
