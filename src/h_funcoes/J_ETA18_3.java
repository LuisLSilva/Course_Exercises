package h_funcoes;



public class J_ETA18_3 {

    //Função 1 - Maior número da lista
    public static int maiorNumeroDaLista(int numeros[], int tamanho) {
        int maior=0, temp=0;
        int maior2=0, temp2=0;

        for(int a=0; a<tamanho-1; a++) {
            if(numeros[a]<numeros[a+1]) {
                temp=numeros[a+1];

                if(temp>maior) {
                    maior=temp;
                }
            } else {
                temp2=numeros[a];

                if(temp2>maior2) {
                    maior2=temp2;
                }
            }
        }

        if(maior>maior2) {
            System.out.println("O maior número do array é:"+maior);
            return maior;
        }
        else {
            System.out.println("O maior número do array é:"+maior2);
            return maior2;
        }
    }

    //Função 2 - Média da lista
    public static double media(int numeros[], int tamanho) {
        int total=0;
        double media=0.0;

        for(int a=0; a<tamanho; a++) {
            total += numeros[a];
        }

        media = total/tamanho;

        System.out.println("A média dos arrays é:"+media);
        return media;
    }

    //Função 3 - Conta as letras maiusculas da lista
    public static int contaMaiusculas(String word[]) {

        int count = 0;
        char x = 'A';

        for(int a=0; a<word.length; a++) {
            x = 'A';
            for(int b=0; b<26; b++) {
                x++;

                if(word[a].charAt(0)==x) {
                    count++;
                }
            }
        }
        System.out.println("O número de letras maiúsculas é:"+count);
        return count;
    }

    //Função 4 - Conta as vogais
    public static int contaVogais(String word[]) {
        int count = 0;

        for(int a=0; a<word.length; a++) {

            if(word[a].charAt(0)=='a' || (word[a].charAt(0)=='e') || (word[a].charAt(0)=='i') || (word[a].charAt(0)=='o') || (word[a].charAt(0)=='u')) {

                count++;
            }
        }
        System.out.println("O número de vogais:"+count);
        return count;
    }


    public static void main(String[] args) {
        int array[]= {110,2,4,70,25,10,9,15};
        String array2[] = {"M", "a", "G", "e", "i", "F", "GG"};

        maiorNumeroDaLista(array,array.length);
        media(array, array.length);
        contaMaiusculas(array2);
        contaVogais(array2);
    }
}




