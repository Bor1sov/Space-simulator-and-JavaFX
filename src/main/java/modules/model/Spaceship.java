package modules.model;

import modules.exceptions.InvalidShipActionException;

public class Spaceship implements Damageable {
    private final String shipName;
    private int currentHullStrength;
    private int currentEnergy;
    private int baseAttack;
    private final int energyCostPerShot;
    private final int maxEnergy;
    protected boolean overdriveActive;
    private ShipStatus status;
    public Spaceship(String shipName, int currentHullStrength, int currentEnergy,
                     int baseAttack,int energyCostPerShot, int maxEnergy){
        this.shipName = shipName;
        this.currentHullStrength = currentHullStrength;
        this.currentEnergy = Math.min(currentEnergy, maxEnergy);
        this.baseAttack = baseAttack;
        this.energyCostPerShot = energyCostPerShot;
        this.maxEnergy = maxEnergy;
        this.overdriveActive = false;
        this.status = ShipStatus.ACTIVE;
    }
    @Override
    public void takeDamage(int damageValue){
        getDamage(damageValue);
    }
    @Override
    public boolean isDestroyed(){
        return currentHullStrength <= 0;
    }
    public void getDamage(int damageValue){
        if (damageValue < 0){
            throw new InvalidShipActionException("Похоже нас лечат");
        }else{
            int updatedHull = currentHullStrength - damageValue;
            if(updatedHull <= 0){
                System.out.println(ShipStatus.DESTROYED);
                this.status = ShipStatus.DESTROYED;
                currentHullStrength = 0;
            }else{
                currentHullStrength = currentHullStrength - damageValue;
            }
        }
    }
    public void rechargeEnergy(int amount){
        if(this.status == ShipStatus.DESTROYED){
            throw  new InvalidShipActionException("Корабль разрушен, нельзя уйти в овердрайв!");
        }else{
            if(amount <= 0){
                throw new InvalidShipActionException("Нельзя зарядить на ноль или отрицательное значение");
            }else{
                currentEnergy = currentEnergy +amount;
                if (currentEnergy > maxEnergy){
                    if(!overdriveActive){
                        System.out.println(ShipStatus.OVERDRIVE);
                        this.status = ShipStatus.OVERDRIVE;
                        baseAttack = baseAttack * 2;
                        currentEnergy = maxEnergy;
                        overdriveActive = true;
                    }else{
                        currentEnergy = maxEnergy;
                    }
                }
            }
        }
    }
    public void attack(Spaceship target){
        if(target == null){
            throw new InvalidShipActionException("Противник не существует!");
        }else if (energyCostPerShot < 0){
            throw new InvalidShipActionException("Не бывает отрицательного роста энергии!");
        }else if(isDestroyed()){
            throw new InvalidShipActionException("подбитый корабль не может вести огонь!");
        }else{
            if(currentEnergy < energyCostPerShot){
                throw new InvalidShipActionException("Энергии недостаточно для атаки");
            }
            else{
                target.getDamage(baseAttack);
                currentEnergy = currentEnergy - energyCostPerShot;
                System.out.println(shipName + " атаковал корабль " + target.shipName);
            }
        }
    }
    public String getStatus(){
//        System.out.println(status.getDescription());
//        System.out.println("=============== Информация по выбранному кораблю ===============");
//        System.out.println("                Название: " + shipName);
//        System.out.println("                Броня: " + currentHullStrength);
//        System.out.println("                Энергия: " + currentEnergy + "/" + maxEnergy);
//        System.out.println("                Базовый урон: " + baseAttack);
//        System.out.println("                " + status.getDescription());
//        System.out.println("================================================================");
        String information = status.getDescription() +
                "\n=============== Информация по выбранному кораблю ===============" +
                "\n                Название: " + shipName +
                "\n                Броня: " + currentHullStrength +
                "\n                Энергия: " + currentEnergy + "/" + maxEnergy +
                "\n                Базовый урон: " + baseAttack +
                "\n                " + status.getDescription() +
                "\n================================================================";
        return information;
    }
}
