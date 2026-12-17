//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    private final static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int option;
        GeometricForm geometricForm = null;
        while(true) {
            System.out.println("Escolha a forma geometrica para calcular a area");
            System.out.println("1 - Quadrado");
            System.out.println("2 - Retangulo");
            System.out.println("3 - Circulo");
            System.out.println("4 - Sair do programa");
            option = sc.nextInt();
            if (option == 1) {
                geometricForm = createSquare();

            } else if (option == 2) {
                geometricForm = createRectangle();
            } else if (option == 3) {
                geometricForm = createCircle();
            } else if (option == 4) {
                break;
            } else {

                System.out.println("Opçcao invalida");
                continue;
            }

            System.out.println("O resultado do calculo da area foi de " + geometricForm.getArea());
            }


            }

    private static GeometricForm createSquare(){
        System.out.println("Informe os tamanhos dos lados");
        var side = sc.nextDouble();
        return new Square(side);
    }

    private static GeometricForm createRectangle(){
        System.out.println("Informe a base");
        var base = sc.nextDouble();
        System.out.println("Informe a altura");
        var height = sc.nextDouble();
        return new Rectangle(height,base);
    }
    private static GeometricForm createCircle(){
        System.out.println("Informe o raio:");
        var radius= sc.nextDouble();
        return new Circle(radius);
    }

}