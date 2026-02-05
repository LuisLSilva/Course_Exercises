package g_classe_string;

import java.util.Scanner;

public class C_Strings3 {

    public static void main(String[] args) {
        String texto = "Nome completo:";
        String nome, apelido;

        System.out.print("Introduza o primeiro nome:");
        Scanner input = new Scanner(System.in);
        nome = input.next();

        System.out.println("");
        System.out.print("Introduza o apelido:");
        apelido = input.next();

        System.out.println("");
        texto = texto+nome+" "+apelido;
        System.out.println(texto);

    }
}
