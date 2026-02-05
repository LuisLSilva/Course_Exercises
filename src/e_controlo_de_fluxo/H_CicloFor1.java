package e_controlo_de_fluxo;

public class H_CicloFor1 {

    public static void main(String[] args) {
        int a;

        for(a=0; a<5; a++) {
            System.out.println("a = "+a);
        }

        System.out.println("");

        for(a=0; a<15; a+=3) {
            System.out.println("a = "+a);
        }

        System.out.println("");

        for(a=10; a>5; a--) {
            System.out.println("a = "+a);
        }

        System.out.println("");

        for(a=10; a>5; a-=2) {
            System.out.println("a = "+a);
        }
    }
}