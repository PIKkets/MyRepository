package mygit;

public class C {
    public int detectDistance(int[] sensorReadings) {
        int minDistance = Integer.MAX_VALUE;
        for (int reading : sensorReadings) {
            if (reading < minDistance) {
                minDistance = reading;
            }
        }
        return minDistance;
    }
    
    public int calculateAverageDistance(int[] sensorReadings) {
        int sum = 0;
        for (int reading : sensorReadings) {
            sum += reading;
        }
        return sum / sensorReadings.length;
    }
    
    public int findMaxDistance(int[] sensorReadings) {
        int maxDistance = Integer.MIN_VALUE;
        for (int reading : sensorReadings) {
            if (reading > maxDistance) {
                maxDistance = reading;
            }
        }
        return maxDistance;
        }
    public boolean isObstacleNear(int[] sensorReadings) {
        for (int reading : sensorReadings) {
            if (reading < 50) {
                System.out.println("⚠️ 경고! 근처에 장애물이 있습니다!");
                return true;
            }
        }
        return false;

    }
    
    public static void main(String[] args) {
        C robot = new C();
        int[] distances = {100, 85, 120, 95, 110};

        System.out.println("=== Master 브랜치: 로봇 센서 정보 ===");

        System.out.println("=== Alice 브랜치: 로봇 센서 정보 ===");

        System.out.println("감지된 가장 가까운 거리: " + robot.detectDistance(distances) + "cm");
        System.out.println("평균 거리: " + robot.calculateAverageDistance(distances) + "cm");

        System.out.println("감지된 가장 먼 거리: " + robot.findMaxDistance(distances) + "cm");

        robot.isObstacleNear(distances);

    }
}