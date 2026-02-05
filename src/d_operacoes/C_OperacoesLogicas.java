package d_operacoes;

public class C_OperacoesLogicas {

    public static void main(String[] args) {
        int x=10, y=20, z=10, k=5;

        System.out.println(("X=")+x+(" Y=")+y+(" Z="+z)+(" K =")+k);
        System.out.println("1 - verdadeiro, 0 - falso");
        System.out.println("x menor que y e x menor ou igual a k = "+((x<y) && (x<=k)));
        System.out.println("z maior ou igual a y ou z diferente de x = "+((z>=y) || (z!=x)));
        System.out.println("Não é verdade que x equivale a z = "+(!(x==z)));
        System.out.println("O contrário de k maior que y = "+!(k>y));

    }
}