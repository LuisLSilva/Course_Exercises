package e_controlo_de_fluxo;

import java.util.Scanner;

public class D_Switch {

    public static void main(String[] args) {
        int a;

        System.out.print("Introduza um número de 1 a 3:");
        Scanner input = new Scanner(System.in);
        a = input.nextInt();

        switch(a) {
            case 1:
                System.out.println("O número introduzido foi 'UM'");
                break;

            case 2:
                System.out.println("O número introduzido foi 'DOIS'");
                break;

            case 3:
                System.out.println("O número introduzido foi 'Três'");
                break;

            default:
                System.out.println("Tem de introduzir um número de 'UM' a 'TRêS");
        }
    }
}
