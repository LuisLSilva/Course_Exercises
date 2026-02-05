package f_arrays;

public class A_Vectores1 {

    public static void main(String[] args) {
        int numeros[] = new int[8];
        int ind;

        numeros[0]=100;
        numeros[2]=80;
        numeros[3]=220;
        numeros[6]=50;
        numeros[7]=500;

        System.out.println("Número na posição 3: "+numeros[3]);
        System.out.println(" ");

        for(ind=0; ind<8; ind++) {
            System.out.println("O valor na posição:"+ind+": "+numeros[ind]);
        }
    }
}
