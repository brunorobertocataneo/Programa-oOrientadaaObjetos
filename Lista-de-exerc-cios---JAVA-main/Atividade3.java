import java.util.Scanner;

public class Atividade3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite os três lados do triângulo:");
        double lado1 = scanner.nextDouble();
        double lado2 = scanner.nextDouble();
        double lado3 = scanner.nextDouble();

        System.out.println("Digite os três ângulos do triângulo:");
        double angulo1 = scanner.nextDouble();
        double angulo2 = scanner.nextDouble();
        double angulo3 = scanner.nextDouble();

        boolean ladosValidos = Double.isFinite(lado1) && Double.isFinite(lado2)
                && Double.isFinite(lado3) && lado1 > 0 && lado2 > 0 && lado3 > 0
                && lado1 + lado2 > lado3 && lado1 + lado3 > lado2 && lado2 + lado3 > lado1;
        boolean angulosValidos = angulo1 > 0 && angulo2 > 0 && angulo3 > 0
                && Math.abs(angulo1 + angulo2 + angulo3 - 180) < 0.000001;
        if (!ladosValidos || !angulosValidos) {
            System.out.println("Os lados e ângulos informados não formam um triângulo.");
            scanner.close();
            return;
        }

        if (angulo1 == 90 || angulo2 == 90 || angulo3 == 90) {
            System.out.println("O triângulo é Retângulo.");
        } else if (angulo1 > 90 || angulo2 > 90 || angulo3 > 90) {
            System.out.println("O triângulo é Obtusângulo.");
        } else {
            System.out.println("O triângulo é Acutângulo.");
        }

        if (lado1 == lado2 && lado2 == lado3) {
            System.out.println("O triângulo é Equilátero.");
        } else if (lado1 == lado2 || lado2 == lado3 || lado1 == lado3) {
            System.out.println("O triângulo é Isósceles.");
        } else {
            System.out.println("O triângulo é Escaleno.");
        }

        scanner.close();
    }
}
