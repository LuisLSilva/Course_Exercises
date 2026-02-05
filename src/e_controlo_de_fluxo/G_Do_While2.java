package e_controlo_de_fluxo;

import java.util.Scanner;

public class G_Do_While2 {

    public static void main(String[] args) {
        int ano=0;
        boolean bissexto=false;
        char resposta = 0;

        do {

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
                    System.out.println("O ano de "+ ano+" é bissexto");
                } else {
                    System.out.println("O ano de "+ ano+" não é bissexto");
                }

                System.out.println(" ");
                System.out.println("Pretende continuar? (S/N)");
                resposta = input.next().charAt(0);
                System.out.println(" ");

            }
            else {
                System.out.println("O ano a introduzir tem de ser maior que zero");
            }

        } while(resposta=='S');

        System.out.println("Fim do Programa");
    }
}
