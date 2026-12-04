package outrostopicos;

/**
 * Funções (sintaxe).
 *
 *   public static <tipoRetorno> nome(<parâmetros>) {
 *       comandos
 *       return valor;   // só se o tipo de retorno não for void
 *   }
 *
 * - Funções representam um processamento com significado
 *   (ex.: Math.sqrt(double), System.out.println(String)).
 * - Podem receber dados de entrada (parâmetros ou argumentos).
 * - Podem ou não retornar uma saída.
 * - Em orientação a objetos, funções dentro de classes se chamam "métodos".
 */
public class Ex09FuncoesExemplos {

    public static void main(String[] args) {

        // Sem parâmetro e sem retorno
        linha();

        // Com parâmetro e sem retorno
        saudacao("Maria");
        saudacao("João");

        // Com parâmetros e com retorno
        double area = areaRetangulo(3.0, 4.5);
        System.out.println("Área do retângulo: " + area);

        // O retorno pode ser usado direto em outra expressão
        System.out.println("Área de dois retângulos: " + (areaRetangulo(2.0, 2.0) * 2));

        // Retorno boolean: ótimo dentro de if
        int n = 7;
        if (ehPar(n)) {
            System.out.println(n + " é par");
        } else {
            System.out.println(n + " é ímpar");
        }

        // Reaproveitamento: a mesma função usada várias vezes
        System.out.println("Fatorial de 5 = " + fatorial(5));
        System.out.println("Fatorial de 10 = " + fatorial(10));

        linha();
    }

    public static void linha() {
        System.out.println("------------------------------");
    }

    public static void saudacao(String nome) {
        System.out.println("Olá, " + nome + "!");
    }

    public static double areaRetangulo(double largura, double altura) {
        return largura * altura;
    }

    public static boolean ehPar(int numero) {
        return numero % 2 == 0;
    }

    public static long fatorial(int n) {
        long resultado = 1;
        for (int i = 2; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }
}
