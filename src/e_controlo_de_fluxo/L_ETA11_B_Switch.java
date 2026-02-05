package e_controlo_de_fluxo;

import java.util.Scanner;

public class L_ETA11_B_Switch {

    public static void main(String[] args) {
        int num1, num2;
        String operacao;

        System.out.println("Introduza o tipo de operação que deseja fazer: soma, subtracçãoo, multiplicação ou divisão:");
        Scanner input = new Scanner(System.in);
        operacao = input.next();

        if(operacao.equals("soma") || operacao.equals("subtracção") || operacao.equals("multiplicação") || operacao.equals("divisão")) {

            System.out.println("Introduza o primeiro operando:");
            num1 = input.nextInt();

            System.out.println("Introduza o segundo operando:");
            num2 = input.nextInt();

            switch(operacao) {

                case "soma":
                    System.out.println("A soma dos números introduzidos é: "+(num1+num2));
                    break;

                case "subtracção":
                    System.out.println("A subtracção dos números introduzidos é: "+(num1-num2));
                    break;

                case "multiplicação":
                    System.out.println("A multiplicação dos números introduzidos é: "+(num1*num2));
                    break;

                case "divisão":
                    System.out.println("A divisão dos números introduzidos é: "+(num1/+num2));
                    break;

            }
        }
        else {
            System.out.println("A operação que introduziu não existe.");
        }
    }
}
