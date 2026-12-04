package outrostopicos;

/**
 * Operadores bitwise (bit a bit).
 *
 *   &  -> "E" bit a bit          (1 só se os dois bits forem 1)
 *   |  -> "OU" bit a bit         (1 se pelo menos um bit for 1)
 *   ^  -> "OU-exclusivo" (XOR)   (1 se os bits forem DIFERENTES)
 *
 *        89 = 0101 1001
 *        60 = 0011 1100
 *   89 & 60 = 0001 1000 = 24
 *   89 | 60 = 0111 1101 = 125
 *   89 ^ 60 = 0110 0101 = 101
 *
 * Não confunda: && e || são operadores LÓGICOS (com boolean);
 *               &, | e ^ aqui operam sobre os BITS de números inteiros.
 */
public class Ex02OperadoresBitwise {

    public static void main(String[] args) {

        int n1 = 89;
        int n2 = 60;

        System.out.println(n1 & n2);  // 24
        System.out.println(n1 | n2);  // 125
        System.out.println(n1 ^ n2);  // 101

        System.out.println();
        System.out.println("Vendo os bits (Integer.toBinaryString):");
        System.out.println("n1      = " + binario(n1));
        System.out.println("n2      = " + binario(n2));
        System.out.println("n1 & n2 = " + binario(n1 & n2));
        System.out.println("n1 | n2 = " + binario(n1 | n2));
        System.out.println("n1 ^ n2 = " + binario(n1 ^ n2));

        // Literais binários: o prefixo 0b permite escrever o número em binário
        int b = 0b0101_1001;   // o _ é só para facilitar a leitura
        System.out.println();
        System.out.println("0b0101_1001 = " + b);
    }

    // Função auxiliar: mostra o número em binário com 8 dígitos
    public static String binario(int n) {
        String s = Integer.toBinaryString(n);
        while (s.length() < 8) {
            s = "0" + s;
        }
        return s.substring(0, 4) + " " + s.substring(4) + " (" + n + ")";
    }
}
