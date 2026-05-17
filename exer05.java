import java.util.Scanner;

public class exer05 {

    /*
        5. Implemente um algoritmo que
        realize os cálculos da fórmula de Bhaskara e imprima os valores de X

     */

    static void main() {

        Scanner sc = new Scanner(System.in);

        //Declarando as variaveis
        double a, b ,c, delta, xPos, xNeg;

        //Recebendo os números
        System.out.println("Informe o valor de 'a':");
        a = sc.nextDouble();

        System.out.println("Informe o valor de 'b':");
        b = sc.nextDouble();

        System.out.println("Informe o valor de 'c':");
        c = sc.nextDouble();

        //Calculando o valor de delta
        delta = (b * b) - (4*a*c) ;

        //Calcula o x positivo
        xPos = (-b + (Math.sqrt(delta)))/ (2*a);

        //Calcula o x negativo
        xNeg = (-b - (Math.sqrt(delta)))/ (2*a);


        //Imprime os resultados
        System.out.println("X positivo: " + xPos);
        System.out.println("X negativo: " + xNeg);
    }
}
