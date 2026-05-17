import java.util.Arrays;
import java.util.Scanner;

public class exer09 {

    /*
        9. Implemente um algoritmo que dado um texto, e imprima:
        a) A quantidade de vogais
        b) A quantidade de consoantes
        c) A quantidade total de letras
        d) A quantidade de palavras
     */


    static void main() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um texto: ");
        String texto = scanner.nextLine().toLowerCase();

        int qtdVogais = 0, qtdConsoates = 0, qtdLetras = 0;

        //Remove os epaços e conta palavras
        String[] palavras = texto.trim().split("\\s+");
        int qtdPalavras = texto.trim().isEmpty() ? 0 : palavras.length;

        // Percorre cada caractere do texto
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);

            // Verifica se é letra
            if (Character.isLetter(c)) {
                qtdLetras++;

                // Verifica se é vogal
                if ("aáãeéêiíoóôõuú".indexOf(c) != -1) {
                    qtdVogais++;
                } else {
                    qtdConsoates++;
                }
            }
        }


        //Imprime os resultados
        System.out.println("Vogais: " + qtdVogais);
        System.out.println("Consoantes: " + qtdConsoates);
        System.out.println("Letras: " + qtdLetras);
        System.out.println("Palavras: " + qtdPalavras);

    }
}


