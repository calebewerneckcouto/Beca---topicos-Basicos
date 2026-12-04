package outrostopicos;

import java.util.Scanner;

/**
 * Problema exemplo: ler três números inteiros e mostrar o maior deles.
 *
 * VERSÃO 1: tudo dentro do main, SEM funções.
 * Compare com Ex08MaiorComFuncao.
 *
 * Exemplo de entrada para testar:  5 8 3  -> Higher = 8
 */
public class Ex07MaiorSemFuncao {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter three numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a > b && a > c) {
            System.out.println("Higher = " + a);
        } else if (b > c) {
            System.out.println("Higher = " + b);
        } else {
            System.out.println("Higher = " + c);
        }

        sc.close();
    }
}
