package e_controlo_de_fluxo;

public class J_BreakContinue {

    public static void main(String[] args) {
        int a;

        for(a=10; a<=100; a+=10) {
            if(a==50) {
                continue;
            }
            System.out.println(a);
        }

        System.out.println(" ");

        for(a=10; a<=100; a+=10) {
            if(a==50) {
                continue;
            }
            else {
                System.out.println(a);
                break;
            }
        }

        System.out.println(" ");

        a=0;

        do {
            a+=10;

            if(a==50) {
                continue;
            }
            else if(a==90) {
                break;
            }
            System.out.println(a);

        } while(a<=100);

        System.out.println("Fim de programa");

    }
}


