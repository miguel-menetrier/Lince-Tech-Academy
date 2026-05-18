import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class exer10 {

    /*
    10. Implemente um algoritmo que receba uma sequência de X números e:
    a) Imprima todos os números em ordem crescente
    b) Imprima todos os números em ordem decrescente
    c) Imprima o maior número
    d) Imprima o menor número
    e) Imprima a soma dos números
    f) Imprima a média dos números
    g) Imprima a soma dos números pares
    h) Imprima a soma dos números ímpares
     */


    static void main() {

        Scanner sc = new Scanner(System.in);

        double qtdNumeros;

        double maior, menor, soma = 0, media, somaPares = 0, somaImpares = 0;

        ArrayList<Double> numerosArray = new ArrayList<>();

        System.out.println("Informe o quantidade de números: ");
        qtdNumeros = sc.nextDouble();


        for (int i = 0; i < qtdNumeros; i++) {

            double num;
            System.out.println("Insira o " + (i + 1) + "º numero:");
            num = sc.nextDouble();

            numerosArray.add(num);

            if (num % 2 == 0) {
                somaPares += num;
            } else {
                somaImpares += num;
            }

            soma += num;

        }



        //Bubble sort para organizar a array
        int n = numerosArray.size();
        boolean troca;
        for (int i = 0; i < n - 1; i++) {
            troca = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (numerosArray.get(j) > numerosArray.get(j + 1)) {
                    Double temp = numerosArray.get(j);
                    numerosArray.set(j, numerosArray.get(j + 1));
                    numerosArray.set(j + 1, temp);
                    troca = true;
                }
            }
            if (!troca) break;
        }

        //Collections.sort(numerosArray);

        menor = numerosArray.getFirst();
        maior = numerosArray.getLast();

        //Imprime os resultados
        System.out.println("Maior número: " + maior);
        System.out.println("Menor número: " + menor);
        System.out.println("Soma dos número: " + soma);
        System.out.println("Soma dos pares: " + somaPares);
        System.out.println("Soma dos ímpares: " + somaImpares);

        //Imprime em ordem crescente
        System.out.println("Números em ordem cresente: ");
        for (double numero : numerosArray) {

            System.out.print(numero + " ");
        }

        //numerosArray.sort(Collections.reverseOrder());

        //Imprime a array ao contrario para ordem decresente
        System.out.println("\nNúmeros em ordem decresente: ");
        for (int i = numerosArray.size() -1; i >= 0; i--) {

            System.out.print(numerosArray.get(i) + " ");

        }




    }

}
