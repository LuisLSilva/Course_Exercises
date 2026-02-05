package i_excepcoes;

public class A_Excepcoes1 {

    static double dividir(int n, int m) {
        return n/m;
    }


    public static void main(String[] args) {
        double v=0;

        try {
            v = dividir(20,0);
        }
        catch(ArithmeticException e) {
            System.out.println("Não é possivel, dividir 0.");
        }

        System.out.println("v="+v);
    }

}
