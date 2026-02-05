package h_funcoes;



public class H_ETA18_1 {

    public static int posicaoDoNumero (int numeros[], int tamanho, int numeroAProcura) {

        for(int a=0; a<tamanho; a++) {

            if(numeros[a]==numeroAProcura) {

                return numeros[a];
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int array[] = {25,32,-1,27,10,12,30};
        int result =posicaoDoNumero(array,array.length, 30);

        System.out.println(result);
    }
}
