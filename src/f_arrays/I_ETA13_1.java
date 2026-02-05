package f_arrays;



import java.util.Scanner;

public class I_ETA13_1 {

    public static void main(String[] args) {

        int nums[] = new int[5];
        int total=0;
        float media=0.0f;
        String answer;
        Scanner input = new Scanner(System.in);

        for(int i=0; i<nums.length;i++) {
            System.out.print("Introduza o "+(i+1)+"é número:");
            nums[i] = input.nextInt();
            total+=nums[i];
            media = total/(i+1);
        }

        System.out.println("");
        for(int i=0; i<nums.length;i++) {
            System.out.println("posição:"+i+" tem o número "+nums[i]);
        }

        System.out.println("");
        System.out.println("Pretende o total ou a soma destes números? Responda 'total' ou 'média', por favor:");
        System.out.print("R:");
        answer = input.next();

        if(answer.equalsIgnoreCase("total")) {
            System.out.println("O total dos números introduzidos:"+total);
        }
        else if(answer.equalsIgnoreCase("m�dia")) {
            System.out.println("A m�dia dos números introduzidos:"+media);
        }
        else {
            System.out.println("A opcção que escreveu, n�o se encontra no sistema. Por favor, verifique se introduziu 'total ou 'm�dia' correctamente.");
        }
    }
}
