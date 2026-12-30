import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

public class Atividade5Test {
    public static void main(String[] args) {
        StringBuilder entrada = new StringBuilder();
        for (int time = 0; time < 5; time++) {
            entrada.append("17 81 1.75\n18 80 1.75\n");
            for (int jogador = 0; jogador < 9; jogador++) {
                entrada.append("20 70 1.75\n");
            }
        }

        InputStream entradaOriginal = System.in;
        PrintStream saidaOriginal = System.out;
        Locale localeOriginal = Locale.getDefault(Locale.Category.FORMAT);
        ByteArrayOutputStream saida = new ByteArrayOutputStream();
        try {
            Locale.setDefault(Locale.Category.FORMAT, Locale.US);
            System.setIn(new ByteArrayInputStream(entrada.toString().getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(saida, true, StandardCharsets.UTF_8));
            Atividade5.main(new String[0]);
        } finally {
            System.setIn(entradaOriginal);
            System.setOut(saidaOriginal);
            Locale.setDefault(Locale.Category.FORMAT, localeOriginal);
        }

        String resultado = saida.toString(StandardCharsets.UTF_8);
        conferir(resultado, "Quantidade de jogadores com idade inferior a 18 anos: ", 5);
        for (int time = 1; time <= 5; time++) {
            conferir(resultado, "Média das idades do Time " + time + ": ", 215.0 / 11);
        }
        conferir(resultado, "Média das alturas de todos os jogadores do campeonato: ", 1.75);
        conferir(resultado, "Porcentagem de jogadores com mais de 80kg: ", 100.0 / 11);
        System.out.println("Oito verificações passaram.");
    }

    private static void conferir(String resultado, String rotulo, double esperado) {
        int inicio = resultado.indexOf(rotulo);
        if (inicio < 0) {
            throw new AssertionError("Resultado ausente: " + rotulo);
        }
        String valor = resultado.substring(inicio + rotulo.length()).lines().findFirst().orElseThrow();
        double obtido = Double.parseDouble(valor.replace("%", "").strip());
        if (Math.abs(obtido - esperado) > 0.000001) {
            throw new AssertionError(rotulo + "esperado " + esperado + ", obtido " + obtido);
        }
    }
}
