package g_classe_string;

import java.util.Scanner;

public class B_Strings2 {

    public static void main(String[] args) {
        String alta_logica = "Alta Lógica";
        String slogan = "Excelencia em formação";
        String nome, curso;

        System.out.println(alta_logica+slogan);

        System.out.print("Introduza o seu nome:");
        Scanner input = new Scanner(System.in);
        nome = input.next();

        System.out.println("");
        System.out.print("Introduza o seu curso:");
        curso = input.next();

        System.out.println("");
        System.out.println(nome+" faz o curso de "+curso+" na "+alta_logica);

    }
}
