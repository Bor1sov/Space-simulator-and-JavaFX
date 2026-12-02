package modules.model;

import java.util.ArrayList;
import java.util.List;

public class SpaceFleet {
    private final List<Spaceship> spaceFleet = new ArrayList<>();
    public void addShip(Spaceship ship){
        spaceFleet.add(ship);
    }
    public List<Spaceship> getFleet(){
        return spaceFleet;
    }

}
