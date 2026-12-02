package modules.players;

import modules.model.Spaceship;

public class BattleCruiser extends Spaceship{
    private int shieldPower;
    public BattleCruiser(String shipName, int currentHullStrength, int currentEnergy,
                         int baseAttack,int energyCostPerShot, int maxEnergy,
                         int shieldPower){
        super(shipName,currentHullStrength,currentEnergy,
                baseAttack,energyCostPerShot,maxEnergy);
        this.shieldPower = shieldPower;
    }
    @Override
    public void getDamage(int damageValue){
        if (damageValue < 0){
            System.out.println("Нас лечат!");
        }else{
            if(shieldPower == 0){
                super.getDamage(damageValue);
            }
            else if(shieldPower > damageValue){
                shieldPower = shieldPower - damageValue;
            }else{
                super.getDamage(damageValue - shieldPower);
                shieldPower = 0;
            }
        }
    }
    @Override
    public void getStatus(){
        super.getStatus();
        System.out.println("                Остаток щита: " + shieldPower);
    }
}
