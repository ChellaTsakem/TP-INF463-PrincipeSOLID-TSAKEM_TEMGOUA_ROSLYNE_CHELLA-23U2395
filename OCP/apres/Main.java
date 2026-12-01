package ocp.apres;

public class Main {
    public static void main(String[] args) {
        System.out.println("+++++++++++++++++++++++++++++++ OCP : APRÈS REFACTORING +++++++++++++++++++++++++++++++");

        AreaCalculator2 calculator = new AreaCalculator2();

        Shape rectangle = new Rectangle(4, 3);
        Shape circle = new Circle(3);

        System.out.println("Aire du rectangle: " + calculator.calculateArea(rectangle));
        System.out.println("Aire du cercle: " + calculator.calculateArea(circle));
        System.out.println("+++++++++++++++++++++++++++++++ FIN EXÉCUTION OCP APRÈS REFACTORING +++++++++++++++++++++++++++++++\n");

    }
}
