import java.util.Scanner;

public class exer05 {

    /*
        5. Implemente um algoritmo que
        realize os cálculos da fórmula de Bhaskara e imprima os valores de X

     */

    static void main() {

        Scanner sc = new Scanner(System.in);

        //Declarando as variaveis
        double a, b, c, delta, xPos, xNeg;

        //Recebendo os números
        System.out.println("Informe o valor de 'a':");
        a = sc.nextDouble();

        System.out.println("Informe o valor de 'b':");
        b = sc.nextDouble();

        System.out.println("Informe o valor de 'c':");
        c = sc.nextDouble();

        //Calculando o valor de delta
        delta = (b * b) - (4 * a * c);


        //Calculo raiz do delta

        //Define estimativa incial
        double estimativa = delta / 2;

        //Define a precisao do resultado
        double precisao = 0.0000000001;


        //Calcula a difrenca entre estimativa e delta
        double diferenca = (estimativa * estimativa) - delta;

        //Transforma em um valor positivo se necessario
        if (diferenca < 0) {
            diferenca = diferenca * -1;
        }

        //Calcula a raiz utilizando o metodo babilonico
        while (diferenca > precisao) {

            estimativa = (estimativa + (delta / estimativa)) / 2.0;

            diferenca = (estimativa * estimativa) - delta;

            if (diferenca < 0) {
                diferenca = diferenca * -1;
            }
        }

        //Define a raiz de delta
        double raizDelta = estimativa;

        //Calcula o x positivo
        xPos = (-b + raizDelta) / (2 * a);

        //Calcula o x negativo
        xNeg = (-b - raizDelta) / (2 * a);


        //Imprime os resultados
        System.out.println("X positivo: " + xPos);
        System.out.println("X negativo: " + xNeg);
    }
}
