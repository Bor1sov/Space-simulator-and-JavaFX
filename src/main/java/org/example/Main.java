package org.example;
import modules.logic.batle.BossFightLogic;
import modules.logic.route.RouteCalculation;
import modules.logic.route.map.HazardMap;
import modules.model.SpaceFleet;
import modules.model.Spaceship;
import modules.players.BattleCruiser;
import modules.exceptions.InvalidShipActionException;
import java.util.Scanner;
public class Main{
    void main(){
        BossFightLogic bossFightLogic = new BossFightLogic();
        RouteCalculation routeCalculation = new RouteCalculation();
        HazardMap hazardMap = new HazardMap();
        Spaceship spaceship = new Spaceship("Nebula",9000,1000,
                50,25,200);
        Spaceship evilSpaceship = new Spaceship("StarCraft",8500,1200,
                80,40,200);
        BattleCruiser player1 = new BattleCruiser("Doom",8500,1200,
                80,40,200,500);
        SpaceFleet fleet1 = new SpaceFleet();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите команду для старта: ");
        String startCommand = scanner.nextLine();

        switch (startCommand) {
            case "boss fight" -> bossFightLogic.simulateBattle(1000, 80, 30,
                    1000, 80, 500);
            case "check route" -> routeCalculation.getCalculatedRoute(200);
            case "get hazard map" -> {
                int[][] sectorMap = {
                        {12, 53, 45, 22},
                        {6, 25, 77, 31},
                        {12, 53, 83, 22},
                        {12, 53, 45, 22}
                };
                hazardMap.getHazardMap(38, sectorMap);
            }
            case "get ship info" -> {
                try {
                    evilSpaceship.attack(spaceship);
                }catch (InvalidShipActionException e){
                    System.out.println("Ошибка действия: " + e.getMessage());
                }
                spaceship.getStatus();
            }
            case "get Nebula player info" -> player1.getStatus();
            case "get fleet info" -> {
                fleet1.addShip(spaceship);
                fleet1.addShip(evilSpaceship);
                System.out.println(fleet1.getFleet());
            }
        }
    }
}
