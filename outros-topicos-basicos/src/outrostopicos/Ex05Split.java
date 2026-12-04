package outrostopicos;

import java.util.Scanner;

/**
 * Operação split: divide uma String em partes, gerando um vetor (array).
 *
 *   s    = "potato apple lemon"
 *   vect = s.split(" ")
 *
 *   vect[0] = "potato"
 *   vect[1] = "apple"
 *   vect[2] = "lemon"
 *
 * Exemplo de entrada para testar:  Maria;25;4500.50
 */
public class Ex05Split {

    public static void main(String[] args) {

        String s = "potato apple lemon";
        String[] vect = s.split(" ");

        String word1 = vect[0];
        String word2 = vect[1];
        String word3 = vect[2];

        System.out.println(word1);
        System.out.println(word2);
        System.out.println(word3);
        System.out.println("Quantidade de palavras: " + vect.length);

        // Uso prático: ler uma linha com dados separados por ";"
        Scanner sc = new Scanner(System.in);
        System.out.println();
        System.out.print("Digite nome;idade;salario: ");
        String linha = sc.nextLine();

        String[] campos = linha.split(";");
        String nome = campos[0];
        int idade = Integer.parseInt(campos[1]);         // converte texto -> int
        double salario = Double.parseDouble(campos[2]);  // converte texto -> double

        System.out.println("Nome: " + nome);
        System.out.println("Idade daqui a 1 ano: " + (idade + 1));
        System.out.printf("Salário com aumento de 10%%: %.2f%n", salario * 1.1);

        sc.close();
    }
}
