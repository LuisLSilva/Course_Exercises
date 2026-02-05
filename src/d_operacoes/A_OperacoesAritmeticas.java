package d_operacoes;

public class A_OperacoesAritmeticas {

    public static void main(String[] args) {
        int a,b,c,d;
        a=b=10;
        c=5; d=2;

        System.out.println("a="+a+"  b="+b+"  c="+c+"  d="+d);
        System.out.println("A soma de a com b "+(char)130+" = "+(a+b));
        System.out.println("A soma de a com b, menos c"+(char)130+" = "+((a+b)-c));
        System.out.println("A multiplição de a com c"+(char)130+" = "+(a*c));
        System.out.println("A multiplição de a com c, a dividir por d "+(char)130+" = "+(a*c/d));
        System.out.println("O resto da divisão de a+1 por d"+(char)130+" = "+(a+1)%d);
        System.out.println("A vari"+(char)97+"vel a vale "+(++a));
        System.out.println("A vari"+(char)97+"vel b vale "+(b++));
        System.out.println("A vari"+(char)97+"vel b vale "+(b));
        System.out.println("A vari"+(char)97+"vel c vale "+(--c));
        System.out.println("A vari"+(char)97+"vel d vale "+(d--));
        System.out.println("A vari"+(char)97+"vel d vale "+(d));

    }
}
