package outrostopicos;

/**
 * Funções interessantes para String.
 *
 *   Formatar:   toLowerCase(), toUpperCase(), trim()
 *   Recortar:   substring(inicio), substring(inicio, fim)
 *   Substituir: replace(char, char), replace(String, String)
 *   Buscar:     indexOf, lastIndexOf
 *
 * Os traços "-" na saída servem para enxergar os espaços no início e no fim.
 * Lembre: a primeira posição de uma String é 0.
 */
public class Ex04FuncoesString {

    public static void main(String[] args) {

        String original = "abcde FGHIJ ABC abc DEFG ";

        String s01 = original.toLowerCase();       // tudo minúsculo
        String s02 = original.toUpperCase();       // tudo maiúsculo
        String s03 = original.trim();              // remove espaços do início e do fim
        String s04 = original.substring(2);        // da posição 2 até o fim
        String s05 = original.substring(2, 9);     // da posição 2 até a 8 (o 9 NÃO entra)
        String s06 = original.replace('a', 'x');   // troca caractere
        String s07 = original.replace("abc", "xy"); // troca texto
        int i = original.indexOf("bc");            // primeira ocorrência
        int j = original.lastIndexOf("bc");        // última ocorrência

        System.out.println("Original: -" + original + "-");
        System.out.println("toLowerCase: -" + s01 + "-");
        System.out.println("toUpperCase: -" + s02 + "-");
        System.out.println("trim: -" + s03 + "-");
        System.out.println("substring(2): -" + s04 + "-");
        System.out.println("substring(2, 9): -" + s05 + "-");
        System.out.println("replace('a', 'x'): -" + s06 + "-");
        System.out.println("replace('abc', 'xy'): -" + s07 + "-");
        System.out.println("Index of 'bc': " + i);
        System.out.println("Last index of 'bc': " + j);

        // Extras úteis
        System.out.println();
        System.out.println("length(): " + original.length());            // tamanho
        System.out.println("charAt(6): " + original.charAt(6));          // caractere na posição 6
        System.out.println("contains(\"FGH\"): " + original.contains("FGH"));
        System.out.println("indexOf(\"zzz\"): " + original.indexOf("zzz") + "  (-1 = não encontrado)");
        System.out.println("equalsIgnoreCase: " + "Java".equalsIgnoreCase("JAVA"));

        // Importante: String é imutável. Os métodos devolvem uma NOVA String,
        // a original não muda.
        original.toUpperCase();
        System.out.println("Original continua igual: -" + original + "-");
    }
}
