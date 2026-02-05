package f_arrays;

public class F_Vectores6 {

    public static void main(String[] args) {
        char alfanum1[] = new char[6];
        float nums[]= {122.5f, 3.14f, 2.87f};
        int ind;

        alfanum1[0]='L';
        alfanum1[1]='i';
        alfanum1[2]='s';
        alfanum1[3]='b';
        alfanum1[4]='o';
        alfanum1[5]='a';

        System.out.println("Caracter na posicao 3 de alfanum1: "+alfanum1[3]);
        System.out.println("Número na posição de nums: "+nums[1]);

        System.out.println("Array alfanum1: ");

        for(ind=0; ind<6; ind++) {
            System.out.println(alfanum1[ind]);
        }
    }
}
