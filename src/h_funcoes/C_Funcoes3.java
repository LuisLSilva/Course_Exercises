package h_funcoes;


public class C_Funcoes3 {

    public static void funcao(int a, int b) {
        a=a+1;
        b=b+1;

        System.out.println("A variável a dentro da funcao tem o valor:"+a);
        System.out.println("A variável b dentro da funcao tem o valor:"+b);

    }

    public static void main(String[] args) {
        int a=0, b=0;
        System.out.println("A variável a antes de entrar na funcao tem o valor:"+a);
        System.out.println("A variável b antes de entrar na funcao tem o valor:"+b);

        funcao(a,b);

        System.out.println("A variável a depois de entrar na funcao tem o valor:"+a);
        System.out.println("A variável b depois de entrar na funcao tem o valor:"+b);
    }
}
