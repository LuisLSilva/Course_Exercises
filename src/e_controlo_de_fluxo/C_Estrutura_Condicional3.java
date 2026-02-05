package e_controlo_de_fluxo;

import java.util.Scanner;
import java.util.Scanner;

public class C_Estrutura_Condicional3 {

    public static void main(String[] args) {
        int ano=0;
        boolean bissexto=false;

        System.out.print("Introduza o ano que pretende verificar:");
        Scanner input = new Scanner(System.in);
        ano = input.nextInt();

        if(ano>0) {
            if(ano%4==0) {
                if(ano%100==0) {
                    if(ano%400==0) {
                        bissexto=true;
                    }
                    else {
                        bissexto=false;
                    }
                }
                else {
                    bissexto=false;
                }
            }
            else {
                bissexto=false;
            }

            if(bissexto) {
                System.out.println("O ano de "+ ano +" é bissexto");

            }
            else {
                System.out.println("O ano de "+ ano +" não é bissexto");
            }
        }
        else {
            System.out.println("O ano que introduzir tem que ser maior que zero");
        }

    }
}



