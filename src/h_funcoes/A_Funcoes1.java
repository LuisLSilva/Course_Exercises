package h_funcoes;

public class A_Funcoes1 {

    public static int max(int a, int b) {
        if(a>=b) {
            return a;
        }
        else {
            return b;
        }
    }


    public static void main(String[] args) {
        int x=2, y=3, z=5;
        System.out.println("x="+x+" y="+y+" z="+z);
        System.out.println("O maior entre x e y:"+max(x,y));
        System.out.println("O maior entre x e z:"+max(x,z));
        System.out.println("O maior entre x e z:"+max(y,z));
    }
}