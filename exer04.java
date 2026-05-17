import java.util.Scanner;

public class exer04 {


    /*
        Monte um algoritmo que receba dois números decimais,
        e imprima o menor múltiplo comum entre eles.
     */
    static void main() {
        Scanner sc = new Scanner(System.in);

        //Recebe os numeros
        System.out.print("Digite o primeiro número: ");
        int num1 = sc.nextInt();

        System.out.print("Digite o segundo número: ");
        int num2 = sc.nextInt();

        int maior;

        //Descobre o maior número
        if (num1 > num2) {
            maior = num1;
        } else {
            maior = num2;
        }

        int mmc = maior;

        //
        while (true) {

            if (mmc % num1 == 0 && mmc % num2 == 0) {
                break;
            }

            mmc++;
        }

        //Imprime o resultado
        System.out.println("Minimo multiplo comum: " + mmc);



    }

}
