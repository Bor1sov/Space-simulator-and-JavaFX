package modules.logic.route.map;

public class HazardMap {
    public static void checkHazard(int[][] sectorMap, int maxSafeThreat){
        int count = 0;
        int dangerousCoordinatesCounter = 0;
        int maxDangerLevel = 0;
        for(int i = 0;i <sectorMap.length;i++){
            for(int j = 0; j < sectorMap[i].length;j++){
                System.out.println("Сейчас мы находимся на координате: "  + "y = " + i + " x = " + j +
                        " Значение угрозы: " + sectorMap[i][j]);
                if(sectorMap[i][j] > maxSafeThreat){
                    System.out.println("Клетка опасна! Передаю координаты: " + "y = " + i + " x = " + j);
                    dangerousCoordinatesCounter++;
                }
                if(maxDangerLevel < sectorMap[i][j]){
                    maxDangerLevel = sectorMap[i][j];
                }
                count++;
            }
        }
        System.out.println("Всего проверено клеток: " + count + " Найдено опасных: "
                + dangerousCoordinatesCounter + " Максимальный уровень угрозы: " + maxDangerLevel);
    }
    public void getHazardMap(int maxSafeThreat, int [][] sectorMap){
        if(sectorMap.length == 0 || maxSafeThreat < 0){
            System.out.println("Ошибка, карты нет, мы потерялись!");
        }else{
            checkHazard(sectorMap,maxSafeThreat);
        }
    }
}
