import java.util.Scanner;

public class exer03 {


    /*
         3. Monte um algoritmo que receba dois números,
            realize a subtração entre eles e
            retorne o valor absoluto (positivo) da operação.
     */

    static void main() {
        Scanner sc = new Scanner(System.in);

        //Criando variáveis para receber os números e resultados
        double num1, num2, resultado;


        //Recebendo os números
        System.out.println("Informe o primeiro número:");
        num1 = sc.nextDouble();

        System.out.println("Informe o segundo número:");
        num2 = sc.nextDouble();

        //Define "resultado" como o valor da subtração
        resultado = num1 - num2;

        //Se o resultado for negativo, converte para positivo
        if (resultado < 0 ){

            resultado = resultado * -1;
        }

        //Imprime o resultado
        System.out.println("O valor absoluto é: " + resultado);







    }
}
