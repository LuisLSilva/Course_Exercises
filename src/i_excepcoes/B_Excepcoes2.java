package i_excepcoes;


public class B_Excepcoes2 {

    static double dividir(int n, int m) throws Exception {
        if(m==0) {
            throw new Exception();
        }
        else {
            return n/m;
        }
    }


    public static void main(String[] args) {
        double v=0;

        try {
            v = dividir(20,0);
        }
        catch(Exception e) {
            System.out.println("Ocorreu uma excepcao numero:"+e);
        }
    }

}
