package e_controlo_de_fluxo;

import java.util.Scanner;

public class K_ETA11_A_If_Else {

    public static void main(String[] args) {
        int num1=0, num2=0;

        System.out.print("Introduze o 1º número:");
        Scanner input = new Scanner(System.in);
        num1 = input.nextInt();
        System.out.println("");

        System.out.print("Introduze o 2º número:");
        num2 = input.nextInt();
        System.out.println("");

        if(num1>num2) {
            System.out.println("O número maior dos dois número introduzido é: "+num1);
        }
        else {
            System.out.println("O número maior dos dois números introduzido é: "+num2);
        }
    }
}