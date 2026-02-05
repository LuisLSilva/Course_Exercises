package h_funcoes;

import java.util.Scanner;

public class F_Funcoes6 {

    private static long factorial(int n) {
        if(n>1) {
            return n*factorial(n-1);
        }
        else {
            return 1;
        }
    }

    public static void main(String[] args) {
        int numero;
        long resultado;

        System.out.print("Introduza um número: ");
        Scanner input = new Scanner(System.in);
        numero = input.nextInt();

        resultado = factorial(numero);
        System.out.println("Factorial de "+numero+" = "+resultado);
    }
}
