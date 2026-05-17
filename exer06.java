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

        //Calcula a hipotenusa - raiz da soma dos catetos ao quadrado
        hipotenusa = Math.sqrt((catetoA * catetoA) + (catetoB * catetoB));

        //Imprime o resultado
        System.out.println("A hipotenusa é: " + hipotenusa);

    }
}
