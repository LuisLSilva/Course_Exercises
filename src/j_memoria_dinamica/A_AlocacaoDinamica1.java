package j_memoria_dinamica;

import java.util.Scanner;

public class A_AlocacaoDinamica1 {

    public static void main(String[] args) {
        int tamanho;
        System.out.println("Qual o tamanho do array?");
        Scanner input = new Scanner(System.in);
        tamanho= input.nextInt();

        int array[] = new int[tamanho];
        System.out.println("Array com "+tamanho+" criado com sucesso!");
    }
}
