package f_arrays;

import java.util.Scanner;

public class B_Vectores2 {

    public static void main(String[] args) {
        int numeros[]= new int[8];
        int ind;
        int posicao;

        numeros[0]=100;
        numeros[2]=80;
        numeros[3]=220;
        numeros[6]=50;
        numeros[7]=500;

        do {
            System.out.println("Indique uma posicao a consultar entre 0 a 7 [<0 ou >7 para terminar]:");
            Scanner input = new Scanner(System.in);
            posicao = input.nextInt();
            System.out.println("Numero na posição:"+posicao+": "+numeros[posicao]);
        } while (posicao>=0 && posicao<=7);

        for(ind=0; ind<8; ind++) {
            System.out.println("Valor na posicao:"+ind+" : "+numeros[posicao]);

        }
    }
}
