package h_funcoes;


public class I_ETA18_2 {

    public static boolean par(int numero) {
        if(numero%2==0) {
            System.out.println("O número "+numero+" é par.");
            return true;
        }
        else {
            System.out.println("O número "+numero+" não é par.");
            return false;
        }
    }

    public static int countPar(int a[]) {
        int counter=0;

        for(int x=0; x<a.length; x++) {
            if(a[x]%2==0) {

                counter++;
            }
        }
        System.out.println("O total de números pares, é de:"+counter);
        return counter;
    }

    public static void main(String[] args) {
        int array[] = {1,2,4,70,26,10,12,15};
        par(25);
        countPar(array);
    }
}
