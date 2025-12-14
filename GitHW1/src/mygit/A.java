package mygit;

public class A {
    private int x = 0;
    private int y = 0;
    
    public void moveForward(int steps) {
        x += steps;
        System.out.println("로봇이 앞으로 " + steps + "칸 이동했습니다. 위치: (" + x + ", " + y + ")");
    }
    
    public void moveBackward(int steps) {
        x -= steps;
        System.out.println("로봇이 뒤로 " + steps + "칸 이동했습니다. 위치: (" + x + ", " + y + ")");
    }
    
    public static void main(String[] args) {
        A robot = new A();
        System.out.println("=== 로봇 이동 제어 ===");
        robot.moveForward(5);
        robot.moveBackward(2);
    }
}