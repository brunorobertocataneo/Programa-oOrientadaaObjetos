import java.math.BigInteger;
import java.util.Scanner;

public class Atividade6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = scanner.nextInt();
        
        if (numero < 0) {
            System.out.println("O fatorial requer um número não negativo.");
            scanner.close();
            return;
        }

        BigInteger fatorial = BigInteger.ONE;

        for (long i = 2; i <= numero; i++) {
            fatorial = fatorial.multiply(BigInteger.valueOf(i));
        }

        System.out.println("O fatorial de " + numero + " e igual " + fatorial);
        
        scanner.close();
    }
}
