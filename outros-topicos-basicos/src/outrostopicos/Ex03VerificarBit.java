package outrostopicos;

import java.util.Scanner;

/**
 * Aplicação comum dos operadores bitwise: verificar se um bit está "ligado".
 *
 * A máscara 0b100000 (32) tem apenas o 6º bit ligado.
 * Fazendo (n & mask), todos os outros bits viram 0:
 *
 *    89 = 0101 1001          113 = 0111 0001
 *    32 = 0010 0000           32 = 0010 0000
 *    &  = 0000 0000 (0)       &  = 0010 0000 (32)
 *    -> 6º bit falso          -> 6º bit verdadeiro
 *
 * Exemplo de entrada para testar: 89 (falso) ou 113 (verdadeiro)
 */
public class Ex03VerificarBit {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int mask = 0b100000;   // 32 em binário

        System.out.print("Digite um número inteiro: ");
        int n = sc.nextInt();

        if ((n & mask) != 0) {
            System.out.println("6th bit is true!");
        }
        else {
            System.out.println("6th bit is false");
        }

        System.out.println("Em binário: " + Integer.toBinaryString(n));
        sc.close();
    }
}
