import java.math.BigDecimal;
import java.util.Scanner;

public class Atividade8 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Digite o valor da compra: R$ ");
            BigDecimal valorCompra = scanner.nextBigDecimal();
            System.out.print("Digite o valor pago: R$ ");
            BigDecimal valorPago = scanner.nextBigDecimal();

            if (valorCompra.signum() < 0 || valorPago.signum() < 0
                    || valorCompra.stripTrailingZeros().scale() > 2
                    || valorPago.stripTrailingZeros().scale() > 2) {
                System.out.println("Informe valores não negativos com até duas casas decimais.");
                return;
            }

            BigDecimal troco = valorPago.subtract(valorCompra);
            if (troco.signum() < 0) {
                System.out.println("Valor pago é insuficiente!");
                return;
            }

            System.out.println("Troco: R$ " + troco.setScale(2).toPlainString());
            System.out.println("Cédulas e moedas:");

            int[] denominacoesEmCentavos = {10000, 5000, 2000, 1000, 500, 200, 100, 50, 25, 10, 5, 1};
            BigDecimal restante = troco.movePointRight(2);
            for (int centavos : denominacoesEmCentavos) {
                BigDecimal denominacao = BigDecimal.valueOf(centavos);
                BigDecimal[] partes = restante.divideAndRemainder(denominacao);
                if (partes[0].signum() > 0) {
                    System.out.println(partes[0].setScale(0).toPlainString()
                            + " x R$ " + BigDecimal.valueOf(centavos, 2).toPlainString());
                }
                restante = partes[1];
            }
        }
    }
}