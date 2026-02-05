package d_operacoes;

public class B_OperacoesRelacionais {

    public static void main(String[] args) {
        int x=10, y=20, z=10, k=5;
        System.out.println("X="+x+" Y="+y+ " Z="+z+" K="+k);
        System.out.println("1 - verdadeiro, 0 - falso");
        System.out.println(("X menor que Y = ")+(x<y));
        System.out.println(("X menor ou igual a K = ")+(x<=k));
        System.out.println((("K maior que Y = ")+(k>y)));
        System.out.println(("Z maior ou igual a Y = ")+(z>=y));
        System.out.println(("X equivale a Z = "+(x==z)));
        System.out.println(("Z diferente de X = ")+(z!=x));

    }
}