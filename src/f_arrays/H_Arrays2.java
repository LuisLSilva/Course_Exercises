package f_arrays;

import java.util.Scanner;

public class H_Arrays2 {

    public static void main(String[] args) {
        int numeros[][] = new int[3][4];
        int num, lin, col;
        char resp=' ';

        Scanner input = new Scanner(System.in);

        do {
            do {
                System.out.println("Indique o número que quer inserir (maior que zero)?");
                num = input.nextInt();

            } while(num<=0);

            do {
                System.out.println("Em que linha(1 a 3)?");
                lin = input.nextInt();

            } while(lin<1 || lin>3);

            do {
                System.out.println("Em que linha(1 a 3)?");
                col = input.nextInt();

            } while(col<1 || col>4);

            numeros[lin-1][col-1]=num;

            System.out.println("Quer inserir mais n�meros (S, s)?");
            resp = input.next().charAt(0);

        } while(resp=='S' || resp=='s');


        for(int i=0; i<3; i++) {
            System.out.print("linha "+(i+1)+": ");
            for(int z=0; z<4; z++) {
                System.out.print(numeros[i][z]);
            }
            System.out.println("");
        }
    }
}
