package e_controlo_de_fluxo;

import java.util.Scanner;

public class I_CicloFor2 {

    public static void main(String[] args) {
        int num, qtos, total=0;

        System.out.println("Quantos números quer introduzir?");
        Scanner input = new Scanner(System.in);
        qtos = input.nextInt();

        for(int cont=0; cont<qtos; cont++) {
            System.out.print("Introduza um número:");
            num = input.nextInt();
            total+=num;
        }

        System.out.println("Os números introduzidos somam:"+total);
    }
}