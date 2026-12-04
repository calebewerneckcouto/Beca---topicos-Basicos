package outrostopicos;

import java.util.Scanner;

/**
 * Problema exemplo: ler três números inteiros e mostrar o maior deles.
 *
 * VERSÃO 2: COM funções.
 *   - max(...)        recebe 3 parâmetros e RETORNA um int
 *   - showResult(...) recebe 1 parâmetro e NÃO retorna nada (void)
 *
 * Vantagens: modularização, delegação e reaproveitamento.
 *
 * Exemplo de entrada para testar:  5 8 3  -> Higher = 8
 */
public class Ex08MaiorComFuncao {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter three numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int higher = max(a, b, c);   // chama a função e guarda o retorno
        showResult(higher);

        sc.close();
    }

    // Função com retorno: o tipo de retorno (int) vem antes do nome
    public static int max(int x, int y, int z) {
        int aux;
        if (x > y && x > z) {
            aux = x;
        } else if (y > z) {
            aux = y;
        } else {
            aux = z;
        }
        return aux;
    }

    // Função sem retorno: void
    public static void showResult(int value) {
        System.out.println("Higher = " + value);
    }
}
