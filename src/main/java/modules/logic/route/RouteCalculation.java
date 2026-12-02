package modules.logic.route;

public class RouteCalculation {
    public static void checkEnergyCost(int[] sectorEnergyCosts, int currentEnergy){
        for(int i = 0;i < sectorEnergyCosts.length;i++){
            if(currentEnergy >= sectorEnergyCosts[i]){
                currentEnergy = currentEnergy - sectorEnergyCosts[i];
                System.out.println("Номер секции: " + i + " Расход: " + sectorEnergyCosts[i] +
                                    " Остаток: " + currentEnergy);
            }else {
                System.out.println("Энергия на исходе! Дальнейший переход не возможен");
                break;
            }
        }
    }
    public void getCalculatedRoute(int startEnergy){
        int[] sectorEnergyCosts = {15, 25, 10, 40, 20};
        int currentEnergy = startEnergy;
        if(sectorEnergyCosts.length == 0 || startEnergy < 0){
            System.out.println("Ошибка, полёт не возможен!");
        }else{
            checkEnergyCost(sectorEnergyCosts,currentEnergy);
        }
    }
}
