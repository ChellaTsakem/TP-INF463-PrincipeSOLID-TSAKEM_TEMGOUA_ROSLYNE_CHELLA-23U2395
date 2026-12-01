package isp.apres;

public class MainISP {
    public static void main(String[] args) {
        System.out.println("++++++++++++++++++++ ISP : APRÈS REFACTORING ++++++++++++++++++++");

        HumanWorker human = new HumanWorker();

        human.work();
        human.eat();

        RobotWorker robot = new RobotWorker();

        robot.work();
        System.out.println("++++++++++++++++++++ FIN EXÉCUTION ISP APRÈS REFACTORING ++++++++++++++++++++\n");
    }
}
