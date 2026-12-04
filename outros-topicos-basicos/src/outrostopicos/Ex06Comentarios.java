package outrostopicos;

import java.util.Locale;
import java.util.Scanner;

/*
Este programa calcula as raízes de uma equação do segundo grau.
Os valores dos coeficientes devem ser digitados um por linha.

Tipos de comentário em Java:
  //  ...         comentário de linha
  /*  ...  * /    comentário de bloco (várias linhas)
  /** ... * /    comentário de documentação (Javadoc)

Exemplo de entrada para testar:  1  -3  2   (ou 1 2 5 para delta negativo)
*/
public class Ex06Comentarios {

    /**
     * Comentário Javadoc: documenta classes e métodos.
     * No IntelliJ, passe o mouse sobre o nome do método para ver este texto.
     */
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double a, b, c, delta;

        System.out.println("Digite os valores dos coeficientes:");
        a = sc.nextDouble();
        b = sc.nextDouble();
        c = sc.nextDouble();

        delta = b * b - 4 * a * c; // cálculo do valor de delta

        if (a == 0 || delta < 0.0) {
            // sem raízes reais, ou a = 0 (não é equação do 2º grau)
            System.out.println("Esta equação não possui raízes reais");
        }
        else {
            double x1 = (-b + Math.sqrt(delta)) / (2.0 * a);
            double x2 = (-b - Math.sqrt(delta)) / (2.0 * a);
            System.out.printf("X1 = %.4f%n", x1);
            System.out.printf("X2 = %.4f%n", x2);
        }

        // Dica do IntelliJ: selecione linhas e aperte Ctrl + /
        // para comentar ou descomentar todas de uma vez.

        sc.close();
    }
}
