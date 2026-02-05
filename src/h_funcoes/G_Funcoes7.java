package h_funcoes;

public class G_Funcoes7 {

    public static void imprimir(int i) {
        System.out.println("Número inteiro:"+i);
    }

    public static void imprimir(double i) {
        System.out.println("Número real:"+i);
    }

    public static void imprimir(String i) {
        System.out.println("String:"+i);
    }

    public static void main(String[] args) {
        imprimir(10);
        imprimir(10.10);
        imprimir("dez");
    }
}
