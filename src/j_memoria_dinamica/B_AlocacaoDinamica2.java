package j_memoria_dinamica;

import java.util.Scanner;

public class B_AlocacaoDinamica2 {

    public static void main(String[] args) {
        int tamanho;
        System.out.println("Qual o tamanho do array?");
        Scanner input = new Scanner(System.in);
        tamanho = input.nextInt();

        int array[];

        try {
            array = new int[tamanho];

        }
        catch(Exception e) {
            System.out.println("Não há espaço suficiente em memória");
            System.exit(0);
        }

        System.out.println("Array com "+tamanho+" criado com sucesso!");

    }
}
