public class Atividade10Test {
    public static void main(String[] args) {
        verificar(-7, false);
        verificar(0, false);
        verificar(1, false);
        verificar(2, true);
        verificar(3, true);
        verificar(49, false);
        verificar(97, true);
        verificar(2_147_395_600, false); // 46.340 ao quadrado
        verificar(Integer.MAX_VALUE, true);
        System.out.println("9 casos de primalidade passaram.");
    }

    private static void verificar(int numero, boolean esperado) {
        if (Atividade10.ehPrimo(numero) != esperado) {
            throw new AssertionError("Resultado inesperado para " + numero);
        }
    }
}
