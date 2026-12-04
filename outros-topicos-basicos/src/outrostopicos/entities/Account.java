package outrostopicos.entities;   // pacote: camelCase (tudo minúsculo)

/**
 * Exemplo das convenções de nomes do Java.
 *
 *   Pascal Case (ProductService) -> classes
 *   Camel Case  (lastName)       -> pacotes, atributos, métodos, variáveis e parâmetros
 */
public class Account {                    // classe: PascalCase

    private String holder;                // atributo: camelCase
    private Double balance;

    public Account(String holder, Double balance) {
        this.holder = holder;
        this.balance = balance;
    }

    public String getHolder() {           // método: camelCase
        return holder;
    }

    public Double getBalance() {
        return balance;
    }

    public void deposit(double amount) {  // parâmetro: camelCase
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }
}
