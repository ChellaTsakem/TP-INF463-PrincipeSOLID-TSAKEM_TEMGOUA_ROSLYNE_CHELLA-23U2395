package isp.avant;

public class Main {
    public static void main(String[] args) {
        System.out.println("+++++++++++++++++++++++++++++++ ISP : AVANT REFACTORING +++++++++++++++++++++++++++++++");

        Worker human = new HumanWorker();
        human.work();
        human.eat();

        System.out.println();

        Worker robot = new RobotWorker();
        robot.work();

        try {
            robot.eat();
        } catch (UnsupportedOperationException e) {
            System.out.println("Exception: " + e.getMessage());
        }
        System.out.println("+++++++++++++++++++++++++++++++ FIN EXÉCUTION ISP AVANT REFACTORING +++++++++++++++++++++++++++++++\n");

    }
}
