import java.util.Scanner;

public class exer06 {

    /*
        Implemente um algoritmo que receba as
        medidas dos catetos de um triangulo retângulo,
        e imprima o valor da hipotenusa (teorema de Pitágoras).

     */

    static void main() {

        Scanner sc = new Scanner(System.in);

        //Declarando as variaveis
        double catetoA, catetoB, hipotenusa;

        //Recebendo os números
        System.out.println("Informe o valor de um cateto:");
        catetoA = sc.nextDouble();

        System.out.println("Informe o valor do outro cateto:");
        catetoB = sc.nextDouble();

        double somaCatetos = (catetoA * catetoA) + (catetoB * catetoB);

        //Define estimativa incial
        double estimativa = somaCatetos / 2;

        //Define a precisao do resultado
        double precisao = 0.0000000001;

        //Calcula a difrenca entre estimativa e soma dos catetos
        double diferenca = (estimativa * estimativa) - somaCatetos;

        //Transforma em um valor positivo se necessario
        if (diferenca < 0) {
            diferenca = diferenca * -1;
        }

        //Calcula a raiz utilizando o metodo babilonico
        while (diferenca > precisao) {

            estimativa = (estimativa + (somaCatetos / estimativa)) / 2.0;

            diferenca = (estimativa * estimativa) - somaCatetos;

            if (diferenca < 0) {
                diferenca = diferenca * -1;
            }
        }

        //Define a hipotenusa - raiz da soma dos catetos
        hipotenusa = estimativa;


        //Imprime o resultado
        System.out.println("A hipotenusa é: " + hipotenusa);

    }
}
