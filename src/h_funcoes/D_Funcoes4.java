package h_funcoes;


public class D_Funcoes4 {

    private static void encherArray(int[] a, int n) {
        int i;
        int b=0;
        for(i=0; i<n; i++) {
            a[i]=b;
            b+=2;
        }
    }

    public static void main(String[] args) {
        int a[] = new int[10];
        int i;

        for(i=0; i<10; i++) {
            System.out.println("a["+i+"] = "+a[i]);
        }

        encherArray(a,10);
        System.out.println("");

        for(i=0; i<10; i++) {
            System.out.println("a["+i+"] = "+a[i]);
        }
    }
}
