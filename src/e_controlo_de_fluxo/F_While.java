package e_controlo_de_fluxo;

import java.util.Scanner;

public class F_While {

    public static void main(String[] args) {
        int num, qtos, cont=0, total=0;

        System.out.print("Quantos números quer introduzir?: ");
        Scanner input = new Scanner(System.in);
        qtos = input.nextInt();

        while(cont<qtos) {
            System.out.println("Introduza um número:");
            num = input.nextInt();
            total+=num;
            cont++;
        }

        System.out.println("Os números introduzidos somam:"+total);
    }
}