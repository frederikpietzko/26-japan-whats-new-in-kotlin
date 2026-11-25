package robots;

public class RobotDemo {
    public static void main(String[] args) {
        Robot robot = new Robot("R2", 10);
        robot.charge();
        System.out.println(robot);
        System.out.println(robot.equals(new Robot("R2", 100)));
    }
}
