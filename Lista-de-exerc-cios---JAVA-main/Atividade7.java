import java.util.Scanner;

public class  Atividade7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o primeiro número: ");
        int num1 = sc.nextInt();

        System.out.println("Digite o segundo número: ");
        int num2 = sc.nextInt();
        sc.close();

        if (num1 > num2) {
            int temp = num1;
            num1 = num2;
            num2 = temp;
        }

        if (num1 < 0 || num2 > 20) {
            System.out.println("Informe um intervalo entre 0 e 20.");
            return;
        }

        for (int i = num1; i <= num2; i++) {
            long fatorial = calcularFatorial(i);
            System.out.println("Fatorial de " + i + ": " + fatorial);
        }
    }

    public static long calcularFatorial(int n) {
        if (n < 0 || n > 20) {
            throw new IllegalArgumentException("O argumento do fatorial deve estar entre 0 e 20.");
        }
        long fatorial = 1;
        for (int i = 1; i <= n; i++) {
            fatorial *= i;
        }
        return fatorial;
    }
}