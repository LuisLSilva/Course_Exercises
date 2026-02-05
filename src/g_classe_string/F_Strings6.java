package g_classe_string;

import java.util.Scanner;

public class F_Strings6 {

    public static void main(String[] args) {
        String frase = "O meu nome é ";
        String temp;
        String ftotal;

        //1� frase + input
        System.out.print(frase+":");
        Scanner input = new Scanner(System.in);
        temp = input.next();
        System.out.println("");

        ftotal = frase.concat(temp);
        System.out.println(ftotal);

        //2� frase + input
        ftotal = ftotal.concat(" e o meu clube favorito é o ");
        System.out.print(ftotal+":");
        temp= input.next();
        System.out.println("");

        ftotal = ftotal.concat(temp);
        System.out.println(ftotal);

    }
}
