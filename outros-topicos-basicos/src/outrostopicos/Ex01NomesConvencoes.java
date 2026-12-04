package outrostopicos;

import outrostopicos.entities.Account;

/**
 * Restrições e convenções para nomes.
 *
 * Restrições para nomes de variáveis:
 *   - Não pode começar com dígito: use uma letra ou _
 *   - Não usar acentos ou til
 *   - Não pode ter espaço em branco
 *   - Sugestão: use nomes que tenham um significado
 *
 * Convenções:
 *   - Camel Case  (lastName):       pacotes, atributos, métodos, variáveis e parâmetros
 *   - Pascal Case (ProductService): classes
 *
 * Veja também a classe Account, no pacote outrostopicos.entities.
 */
public class Ex01NomesConvencoes {

    public static void main(String[] args) {

        // ERRADO (não compila ou não é recomendado):
        //   int 5minutes;                  -> começa com dígito
        //   int salário;                   -> tem acento (evitar)
        //   int salario do funcionario;    -> tem espaços

        // CORRETO:
        int _5minutes = 5;
        double salario = 3000.0;
        double salarioDoFuncionario = 4500.0;

        // Nomes com significado: compare
        double x = 1.75;               // ruim: o que é x?
        double alturaEmMetros = 1.75;  // bom: o nome explica o conteúdo

        System.out.println("_5minutes = " + _5minutes);
        System.out.println("salario = " + salario);
        System.out.println("salarioDoFuncionario = " + salarioDoFuncionario);
        System.out.println("x = " + x + " | alturaEmMetros = " + alturaEmMetros);

        // Usando a classe Account (PascalCase) e seus métodos (camelCase)
        Account account = new Account("Maria", 100.0);
        account.deposit(50.0);
        account.withdraw(30.0);
        System.out.println("Titular: " + account.getHolder() + " | Saldo: " + account.getBalance());
    }
}
