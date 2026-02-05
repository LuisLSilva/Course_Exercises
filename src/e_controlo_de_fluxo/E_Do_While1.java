package e_controlo_de_fluxo;

import java.util.Scanner;

public class E_Do_While1 {

    public static void main(String[] args) {
        int num, total = 0;

        do {
            System.out.print("Introduza um número. Para finalizar introduza o valor zero:");
            Scanner input = new Scanner(System.in);
            num = input.nextInt();
            total += num;
        } while (num > 0);

        System.out.println("Os números introduzidos somam: " + total);
    }
}