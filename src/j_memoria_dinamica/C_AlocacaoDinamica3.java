package j_memoria_dinamica;


public class C_AlocacaoDinamica3 {

    static int[] aumentaArray(int array[], int tamanhoActual, int tamanhoAAcrescentar) {

        int novoArray[] = new int[tamanhoActual + tamanhoAAcrescentar];

        for(int i=0; i<tamanhoActual; i++) {
            novoArray[i] = array[i];
        }

        return novoArray;
    }

    public static void main(String[] args) {

        int meuArray[] = new int[1000];
        System.out.println("Quero mais espaço....");

        meuArray = aumentaArray(meuArray, 1000, 5000);

        meuArray[4999]= 200;

        System.out.println(meuArray[4999]);

    }
}
