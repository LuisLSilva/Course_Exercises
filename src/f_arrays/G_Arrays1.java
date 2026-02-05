package f_arrays;

public class G_Arrays1 {

    public static void main(String[] args) {
        char letras[][] = new char[2][26];
        int indice;

        for(indice=0; indice<26; indice++) {
            letras[0][indice] = (char) ((int) 'a' +indice);
            letras[1][indice] = (char) ((int) 'A' +indice);
        }

        System.out.println("Na linha 1, coluna 12 encontra-se a letra"+letras[1][12]);

        for(indice=0; indice<26; indice++) {
            System.out.print(letras[0][indice]);
        }

        System.out.println("");
        System.out.println("");

        for(indice=0; indice<26; indice++) {
            System.out.print(letras[1][indice]);
        }
    }
}
