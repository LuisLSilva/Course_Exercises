package e_controlo_de_fluxo;

import java.util.Scanner;

public class N_ETA11_Ciclo_For {

    public static void main(String[] args) {
        int num=0, resposta=0, total=0;
        double media=0;

        for(int cnt=1; cnt<7; cnt++) {
            System.out.print("Introduza o "+cnt+"é número:");
            Scanner input = new Scanner(System.in);
            resposta = input.nextInt();

            total+=resposta;
            media=total/cnt;
            System.out.println("");
        }

        System.out.println("A média dos números introduzidos é:"+media);
    }
}
