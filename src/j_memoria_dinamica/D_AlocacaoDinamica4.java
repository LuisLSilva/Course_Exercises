package j_memoria_dinamica;

public class D_AlocacaoDinamica4 {

    public static void main(String[] args) {

        //Criamos um array com 1000 posições
        int array[] = new int[1000];

        //As 1000 posições são apagadas
        //delete[] array;

        //São alocados 100 posições para o array
        array = new int[100];

        //Esta instrução vai causar um erro pois o array possui somente 100 posições
        System.out.println(array[999]);

        //delete[] array;


    }

}
