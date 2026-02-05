package e_controlo_de_fluxo;

import java.util.Scanner;

public class M_ETA11_Do_While {

    public static void main(String[] args) {
        int a=0, total=0, cnt=1;
        String resposta, resposta2;
        double media=0.0;

        Scanner input = new Scanner(System.in);

        do {
            System.out.print("Introduza "+cnt+"é número:");

            a = input.nextInt();

            total+=a;
            media=total/cnt;

            System.out.println("");
            System.out.println("Deseja continuar a introduzir números?");
            System.out.println("Digite 'SIM' ou 'N�O'");
            System.out.print("R:");
            resposta = input.next();
            System.out.println("");

            if(resposta.equalsIgnoreCase("sim")){
                cnt++;
            }
            else if(!resposta.equalsIgnoreCase("sim") && !resposta.equalsIgnoreCase("não")) {
                System.out.println("A resposta que introduziu está incorrecta.Escreva 'Sim' ou 'N�o'");
                System.out.println("");
            }

        } while(resposta.equalsIgnoreCase("sim") || !resposta.equalsIgnoreCase("n�o"));


        do {
            System.out.println("");
            System.out.println("Deseja visualizar o resultado da 'média', ou o 'total' dos números introduzidos");
            System.out.print("R:");
            resposta2 = input.next();
            System.out.println("");

            if(!resposta2.equalsIgnoreCase("média") && (!resposta2.equalsIgnoreCase("total"))){

                System.out.println("A resposta introduzida está incorrecta. Tente outra vez");
                System.out.println("");
            }

        } while((!resposta2.equalsIgnoreCase("média")) && (!resposta2.equalsIgnoreCase("total")));

        if(resposta2.equalsIgnoreCase("média")) {
            System.out.println("A média dos números introduzido: "+media);

        } else if(resposta2.equalsIgnoreCase("total")) {
            System.out.println("O total da soma dos numeros introduzidos: "+total);

        }
    }
}


