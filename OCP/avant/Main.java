package ocp.avant;

public class Main {
    public static void main(String[] args) {
        System.out.println("+++++++++++++++++++++++++++++++ OCP : AVANT REFACTORING ++++++++++++++++++++++++++++++");

        AreaCalculator calculator = new AreaCalculator();

        Rectangle rectangle = new Rectangle(5, 4);
        Circle circle = new Circle(3);

        System.out.println("Aire du rectangle: " + calculator.calculateArea(rectangle));
        System.out.println("Aire du cercle: " + calculator.calculateArea(circle));
        System.out.println("+++++++++++++++++++++++++++++++ FIN EXÉCUTION OCP AVANT REFACTORING +++++++++++++++++++++++++++++++\n");

    }
}
