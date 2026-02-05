package c_tipos_de_dados;

public class A_Tipo_de_Dados1 {

    public static void main(String[] args) {
        int relativo=100;
        char alfanum='X';
        boolean logico=true;
        float realf=456.987F;
        double reald=1234.12;

        System.out.println("Relativo:"+relativo);
        System.out.println("Alfanum:"+alfanum);
        System.out.println("Logico:"+logico);
        System.out.println("Realf:"+realf);
        System.out.println("reald:"+reald);

        System.out.println("int destina-se a numeros relativos e vai de -2.147.483.648 a 2.147.483.647");
        relativo=-2147483648;
        System.out.println("valor minimo de int:"+relativo);
        relativo=2147483647;
        System.out.println("valor maximo de int:"+relativo);

        System.out.println("bool pode receber um de dois valores logicos");
        logico=false;
        System.out.println("logicos="+logico);
        logico=true;
        System.out.println("logicos="+logico);

    }
}
