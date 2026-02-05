package e_controlo_de_fluxo;

import java.util.Scanner;

public class B_Estrutura_Condicional2 {

    public static void main(String[] args) {
        int ano=0;

        System.out.print("Introduza o ano que pretende verificar: ");
        Scanner input= new Scanner(System.in);
        ano = input.nextInt();

        if(ano>0) {
            if(ano%4==0) {
                System.out.println("O ano de "+ano+" é bissexto.");
            }
            else {
                System.out.println("O ano de "+ano+" não é bissexto.");
            }
        }
        else {
            System.out.println("O ano a ser introduzido tem que ser maior que 0.");
        }
    }
}