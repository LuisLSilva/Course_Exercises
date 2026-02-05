package c_tipos_de_dados;

public class C_Tipo_de_Dados3 {

    public static void main(String[] args) {
        char c='A';
        char x=65;
        int n=65;
        char letra = (char)101; //Casting directo de um número que retorna o seu correspondente na tabela ASCII

        System.out.println("Valor de c:"+c);
        System.out.println("Valor de c em num"+letra+"rico:"+(int)c);
        System.out.println("Valor de x:"+x);
        System.out.println("Valor de x em num"+letra+"rico:"+(int)x);
        System.out.println("Valor de n:"+n);
        System.out.println("Valor de n em alfanum"+letra+"rico:"+(char)n);

    }
}