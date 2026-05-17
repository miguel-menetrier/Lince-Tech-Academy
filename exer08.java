import java.util.Scanner;

public class exer08 {

    /*
    8. Implemente um algoritmo que receba um número X,
    e imprima sua multiplicação de 1 até 9 (tabuada).
     */

    static void main() {

        Scanner sc = new Scanner(System.in);

        //Declara um variavel
        int valor;

        //Recebe o valor
        System.out.println("Informe um valor: ");
        valor = sc.nextInt();

        //Loop que imprime a tabuada do 1 ao 9
        for (int i = 1; i <= 9; i++) {

            System.out.println( i +" x " + valor + " = " + valor * i);

        }

    }
}
