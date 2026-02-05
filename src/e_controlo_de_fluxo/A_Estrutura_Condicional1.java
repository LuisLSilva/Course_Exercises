package e_controlo_de_fluxo;

import java.util.Scanner;

public class A_Estrutura_Condicional1 {

    public static void main(String[] args) {
        int ano=0;

        Scanner input = new Scanner(System.in);
        System.out.print("Introduza o ano que pretende verificar:");
        ano=input.nextInt();

        if(ano%4==0) {
            System.out.println("O ano de "+ano+" é bissexto");
        }
        else {
            System.out.println("O ano de "+ano+" não é bissexto");
        }
    }
}