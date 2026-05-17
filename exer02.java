import java.util.Scanner;

public class exer02 {


    /*
            2. Monte um algoritmo que receba 5 números,
            e imprima todos os números ímpares recebidos.
     */

    static void main() {
        Scanner sc = new Scanner(System.in);

        //Cria uma array que recebe cinco valores
        int[] numeros = new int[5];


        //Loop que pede para o usuário informar um número 5 vezes, e armazena eles na array
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Informe o " + (i+1) +"º número: ");
            numeros[i] = sc.nextInt();

        }

        //Loop que percorre a array
        for (int numero : numeros) {

            //Se o resultado for diferente de zero, siginifica que é impar
            if (numero % 2 != 0) {
                System.out.println(numero + " é ímpar");
            }

        }


    }
}
