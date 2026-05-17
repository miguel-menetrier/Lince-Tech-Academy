import java.util.Scanner;

public class exer01 {


    /*
            1. Monte um algoritmo que
            receba dois números decimais,
            e dívida o maior número pelo menor número
     */

    static void main() {

        Scanner sc = new Scanner(System.in);

        //Criando duas varáveis double para receber dois números decimais
        double num1;
        double num2;

        //Criando duas variáveis para armazenar o maior e menor valor
        double maior;
        double menor;

        //Extraindo os números
        System.out.println("Informe o primeiro número: ");
        num1 = sc.nextDouble();

        System.out.println("Informe o segundo número: ");
        num2 = sc.nextDouble();


        //Logica para definir qual é o maior e o menor
        if (num1 > num2){

            maior = num1;
            menor = num2;

        } else  {
            maior = num2;
            menor = num1;
        }


        //Exibindo o maior e menor número
        System.out.println("Maior número: " + maior);
        System.out.println("Menor número: " + menor);

        System.out.println("Resultado da divisão: " + maior/menor);



    }


    }
