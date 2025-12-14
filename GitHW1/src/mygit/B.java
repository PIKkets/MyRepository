package mygit;

public class B {
    private int armAngle = 0;
    
    public void raiseArm() {
        armAngle = 90;
        System.out.println("로봇의 팔을 올렸습니다. 각도: " + armAngle + "도");
    }
    
    public void lowerArm() {
        armAngle = 0;
        System.out.println("로봇의 팔을 내렸습니다. 각도: " + armAngle + "도");
    }
    
    public void rotateArm(int angle) {
        armAngle = angle;
        System.out.println("로봇의 팔을 회전했습니다. 각도: " + armAngle + "도");
    }
    
    public void grabObject() {
        System.out.println("로봇이 물체를 집었습니다! 🤖✋");
    }
    
    public static void main(String[] args) {
        B robot = new B();
        System.out.println("=== Bob 브랜치: 로봇 팔 제어 ===");
        robot.raiseArm();
        robot.grabObject();
        robot.rotateArm(45);
        robot.lowerArm();
    }
}