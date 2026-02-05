package h_funcoes;


import java.util.Random;


public class K_ETA18_4 {


    //Função 1 - Imprime Matriz Quadrada
    void ImprimeMatrizQuadrada(int array[][], int dimensao) {

        System.out.println("Função 1 -");
        System.out.println();
        System.out.println("Impressão do array multidimensional:");
        for(int i=0; i<dimensao; i++) {
            for(int j=0; j<array[i].length; j++) {
                System.out.print(array[i][j]);

                if(j<array[i].length-1) {
                    System.out.print(",");
                }

            }
            System.out.println();
        }
    }

    //Função 2 - Soma Diagonal
    int somaDiagonal(int array[][], int dimensao) {
        int total=0;
        int diagonal[] = new int[4];
        int x=0;

        System.out.println();
        System.out.println();
        System.out.println("Função 2 -");
        System.out.println();
        System.out.println("Soma total da diagonal:");
        for(int i=0; i<dimensao; i++) {
            for(int j=0; j<array[i].length; j++) {
                System.out.print(array[i][j]);

                if(j<array[i].length-1) {
                    System.out.print(",");
                }

                if(i==j) {

                    diagonal[x]=array[i][j];
                    total += array[i][j];
                    x++;
                }

            }
            System.out.println();
        }

        System.out.println();
        System.out.print("Os números da diagonal são:");
        for(int diagonalFor: diagonal) {
            System.out.print(+diagonalFor+",");

        }

        System.out.println();
        System.out.println("O total da soma das diagonais é:"+total);
        return total;
    }

    //Função 3 - Preencher Matriz Com Algarismo
    void preencherMatrizCom(int array[][], int dimensao, int valorAPreencher) {

        System.out.println();
        System.out.println();
        System.out.println("Função 3 -");
        System.out.println();
        System.out.println("Preenchimento da matriz com um número definido:");
        for(int i=0; i<dimensao; i++) {
            for(int j=0; j<array[i].length; j++) {

                array[i][j]= valorAPreencher;

                System.out.print(array[i][j]);

                if(j<array[i].length-1) {
                    System.out.print(",");
                }
            }
            System.out.println();
        }
    }

    //Função 4 - Zera Diagonal
    void zeraDiagonal(int array[][], int dimensao) {
        System.out.println();
        System.out.println();
        System.out.println("Função 4 -");
        System.out.println();
        System.out.println("Inserir zeros na diagonal da matriz:");
        for(int i=0; i<dimensao; i++) {
            for(int j=0; j<array[i].length; j++) {

                if(i==j) {
                    array[i][j]=0;
                }

                System.out.print(array[i][j]);

                if(j<array[i].length-1) {
                    System.out.print(",");
                }
            }
            System.out.println();
        }
    }

    public static void main(String arg[]) {

        Random num = new Random();
        int arrayB[][] = {{num.nextInt(100),num.nextInt(100),num.nextInt(100),num.nextInt(100)}, {num.nextInt(100),num.nextInt(100),num.nextInt(100),num.nextInt(100)},{num.nextInt(100),num.nextInt(100),num.nextInt(100),num.nextInt(100)},{num.nextInt(100),num.nextInt(100),num.nextInt(100),num.nextInt(100)}};

        K_ETA18_4 object = new K_ETA18_4();
        object.ImprimeMatrizQuadrada(arrayB,arrayB.length);
        object.somaDiagonal(arrayB,arrayB.length);
        object.preencherMatrizCom(arrayB,arrayB.length,7);
        object.zeraDiagonal(arrayB,arrayB.length);

    }
}
