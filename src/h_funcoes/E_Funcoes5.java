package h_funcoes;


public class E_Funcoes5 {

    static int umNumero = 10;
    static int outroNumero = 20;

    public static void troca(int a, int b) {
        int temporaria = a;
        a = b;
        b = temporaria;
    }

    public static void main(String[] args) {

        System.out.println("Um número: "+umNumero);
        System.out.println("Outro número:"+outroNumero);

        troca(umNumero, outroNumero);

        System.out.println("Apos a troca...");
        System.out.println("Um número: "+umNumero);
        System.out.println("Outro número: "+outroNumero);

    }
}
