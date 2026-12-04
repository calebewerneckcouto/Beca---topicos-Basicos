# Outros Tópicos Básicos em Java

Exemplos do capítulo **Outros tópicos básicos sobre Java** do curso *Java Completo* (Prof. Dr. Nelio Alves – educandoweb.com.br).

Cada classe tem seu próprio método `main` e pode ser executada separadamente.

## Conteúdo

| Arquivo | Tema |
|---|---|
| `Ex01NomesConvencoes` | Restrições para nomes de variáveis e convenções (camelCase / PascalCase) |
| `entities/Account` | Classe de exemplo seguindo as convenções de nomes |
| `Ex02OperadoresBitwise` | Operadores `&`, `\|` e `^` bit a bit |
| `Ex03VerificarBit` | Uso de máscara para verificar se um bit está ligado |
| `Ex04FuncoesString` | `toLowerCase`, `toUpperCase`, `trim`, `substring`, `replace`, `indexOf`, `lastIndexOf` |
| `Ex05Split` | `split` para dividir uma String em partes |
| `Ex06Comentarios` | Comentários de linha, de bloco e Javadoc (equação do 2º grau) |
| `Ex07MaiorSemFuncao` | Maior de três números sem funções |
| `Ex08MaiorComFuncao` | Maior de três números com funções (`max` e `showResult`) |
| `Ex09FuncoesExemplos` | Funções com e sem parâmetros, com e sem retorno |

## Resumo da teoria

### Nomes

- Não pode começar com dígito (use uma letra ou `_`)
- Não usar acentos ou til
- Não pode ter espaço em branco
- Use nomes que tenham significado

| Convenção | Exemplo | Usada em |
|---|---|---|
| Camel Case | `lastName` | pacotes, atributos, métodos, variáveis e parâmetros |
| Pascal Case | `ProductService` | classes |

### Operadores bitwise

| Operador | Significado |
|---|---|
| `&` | "E" bit a bit |
| `\|` | "OU" bit a bit |
| `^` | "OU-exclusivo" (XOR) bit a bit |

```
     89 = 0101 1001
     60 = 0011 1100
89 & 60 = 0001 1000  (24)
89 | 60 = 0111 1101  (125)
89 ^ 60 = 0110 0101  (101)
```

### Funções para String

| Função | O que faz |
|---|---|
| `toLowerCase()` / `toUpperCase()` | Converte para minúsculas / maiúsculas |
| `trim()` | Remove espaços do início e do fim |
| `substring(inicio)` | Recorta da posição `inicio` até o fim |
| `substring(inicio, fim)` | Recorta de `inicio` até `fim - 1` |
| `replace(a, b)` | Substitui caractere ou texto |
| `indexOf(texto)` / `lastIndexOf(texto)` | Posição da primeira / última ocorrência (-1 se não achar) |
| `split(" ")` | Divide a String e devolve um vetor `String[]` |

```java
String[] vect = "potato apple lemon".split(" ");
// vect[0] = "potato", vect[1] = "apple", vect[2] = "lemon"
```

### Comentários

```java
// comentário de linha

/*
   comentário de bloco
*/

/**
 * comentário de documentação (Javadoc)
 */
```

### Funções

```java
public static int max(int x, int y, int z) {   // recebe parâmetros e retorna int
    ...
    return aux;
}

public static void showResult(int value) {      // void: não retorna nada
    System.out.println("Higher = " + value);
}
```

- Representam um processamento que tem significado
- Vantagens: modularização, delegação e reaproveitamento
- Podem receber dados de entrada (parâmetros) e podem ou não retornar uma saída
- Em orientação a objetos, funções em classes se chamam **métodos**

## Como executar

1. Abra a pasta do projeto no IntelliJ IDEA (**File → Open**).
2. Se pedir, configure o JDK (versão 17 ou mais recente).
3. Abra uma classe em `src/outrostopicos` e clique no ▶ ao lado do `main`.
4. Nos programas que leem dados do teclado, digite no painel **Run**. O comentário no topo de cada classe traz um exemplo de entrada.
