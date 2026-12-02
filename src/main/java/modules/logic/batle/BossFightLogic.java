package modules.logic.batle;

public class BossFightLogic {
    public static int calculateHeroDamage(int baseHeroAttack, int currentRoundNumber, int stamina){
        int calculatedHeroAttack = baseHeroAttack;
        if(currentRoundNumber % 3 == 0 && currentRoundNumber!= 0 && stamina >= 20){
            calculatedHeroAttack = calculatedHeroAttack * 2;
        }else if(stamina < 10){
            calculatedHeroAttack = calculatedHeroAttack / 2;
        }
        return  calculatedHeroAttack;
    }
    public static int calculateBossDamage(int baseBossAttack, int currentBossHealth, int maxBossHealth){
        int calculateBossAttack = baseBossAttack;
        if(currentBossHealth < (maxBossHealth * 30)/ 100){
            calculateBossAttack = calculateBossAttack + ((calculateBossAttack *50)/100);
        }
        return calculateBossAttack;
    }
    public static int recover(int current, int amount, int maxLimit){
        return Math.min(current + amount, maxLimit);
    }
    public static void printScore(int heroHealth,int bossHealth){
        System.out.println("############################################");
        System.out.println("                Бой окончен!                ");
        System.out.println("Результаты:                   ");
        System.out.println("Здоровье героя: " + heroHealth );
        System.out.println("Здоровье босса: " + bossHealth );
        System.out.println("############################################");
    }
    public void simulateBattle(int heroHealth, int heroAttack,
                                      int heroStamina,int bossHealth,
                                      int bossAttack, int maxRounds){
        int currentHeroHealth = heroHealth;
        int currentHeroStamina = heroStamina;
        int currentBossHealth = bossHealth;

        System.out.println("\n                Начало боя!             ");
        for(int i = 1; i <= maxRounds;i++){
            currentHeroStamina =  currentHeroStamina - ((currentHeroStamina* 10) / 100);
            currentBossHealth = currentBossHealth - calculateHeroDamage(heroAttack,i,currentHeroStamina);
            if(currentBossHealth <= 0){
                printScore(currentHeroHealth,currentBossHealth);
                System.out.println("                Победил герой!        ");
                break;
            }
            currentHeroHealth = currentHeroHealth - calculateBossDamage(bossAttack,currentBossHealth,bossHealth);
            if(currentHeroHealth <= 0){
                printScore(currentHeroHealth, currentBossHealth);
                System.out.println("                Победил босс!        ");
                break;
            }
            currentHeroStamina = recover(currentHeroStamina,(currentHeroStamina * 25) / 100, heroStamina);
            System.out.println("Здоровье героя: " + currentHeroHealth );
            System.out.println("Здоровье босса: " + currentBossHealth);

            if(i == maxRounds){
                System.out.println("                Ничья!                      ");
            }
        }

    }
}