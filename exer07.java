import java.util.Scanner;

public class exer07 {

    /*
      7. Implemente um algoritmo que
      receba um número decimal, e imprima seu valor fatorial (cálculo fatorial).

     */

    static void main() {

        Scanner sc = new Scanner(System.in);

        //Declarando as variaveis
        double num1, fatorial = 1;

        //Recebendo os números
        System.out.println("Informe o valor de um cateto:");
        num1 = sc.nextDouble();

        //Loop que multiplca o número por todos os antecessores
        for (double i = num1; i >= 1; i--) {

            fatorial = fatorial * i;
        }

        //Imprime o resultado
        System.out.println("O fatorial é: " + fatorial);

    }
}
