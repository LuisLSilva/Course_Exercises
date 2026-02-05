package f_arrays;

import java.util.Scanner;

public class J_ETA13_2 {

    public static void main(String[] args) {
        char array[][]= new char[6][4];
        char x = 'x', letter='x';
        int as = 0, bs=0;
        int lin=0, col=0, cnt=0, cntA=0, cntB=0, points=0;

        System.out.println("O tabuleiro antes do jogador 1, inserir os seus simbolos");

        for(int i=0; i<array.length;i++) {

            for(int j=0; j<array[0].length; j++) {
                array[i][j]= x;
                System.out.print(array[i][j]);
            }

            System.out.println("");
        }

        //Jogador 1 -

        System.out.println("");
        System.out.println("Jogador 1, introduza os seus s�mbolos");
        System.out.println("Introduza os seus 'A's.");
        Scanner input = new Scanner(System.in);

        for (cnt=0; cnt<4; ) {

            do {
                System.out.print("Introduza a linha que quer(1 a 6):");
                lin = input.nextInt();

            } while (lin<0 && lin>6);

            do {
                System.out.print("Introduza a coluna que quer(1 a 4):");
                col = input.nextInt();

            } while (col<0 && col>5);

            System.out.print("Introduza A ou B:");
            letter = input.next().charAt(0);
            System.out.println(" ");

            switch (letter) {
                case 'A':
                    if(letter=='A' && cntA<2) {
                        array[lin-1][col-1] = letter;
                        cntA++;;
                        cnt++;
                    } else {
                        System.out.println("Já inseriu 'A' duas vezes");
                    }
                    break;

                case 'B':
                    if(letter=='B' && cntB<2) {
                        array[lin-1][col-1] = letter;
                        cntB++;;
                        cnt++;
                    } else {
                        System.out.println("Já inseriu 'B' duas vezes");
                    }
                    break;

                default:
                    System.out.println("Inseriu a letra errada");
                    System.out.println("");
            }
        }

        // - Tabuleiro a meio do jogo
//		System.out.println("");
//		System.out.println("");
//		System.out.println("O tabuleiro DEPOIS do JOGADOR1, inserir os seus simbolos");
//
//		for(int i=0; i<array.length;i++) {
//
//			for(int j=0; j<array[0].length; j++) {
//				System.out.print(array[i][j]);
//			}
//
//			System.out.println("");
//		}

        //Jogador 2 -
        System.out.println("");
        System.out.println("Jogador 2 -");
        System.out.println("Tente adivinhar os simbolos A e B, inseridos pelo o jogador 1");


        for (cnt=0; cnt<6; cnt++) {

            do {
                System.out.print("Introduza a linha que quer pesquisar(1 a 6):");
                lin = input.nextInt();

            } while (lin<0 && lin>6);

            do {
                System.out.print("Introduza a coluna que quer pesquisar(1 a 4):");
                col = input.nextInt();

            } while (col<0 && col>5);

            if(array[lin-1][col-1]=='A') {
                System.out.println("");
                System.out.println("Muito bem, acertou no 'A', ganhou 10 pontos");
                System.out.println("");
                points += 10;
            }
            else if(array[lin-1][col-1]=='B') {
                System.out.println("");
                System.out.println("Muito bem, acertou no 'B', ganhou 5 pontos");
                System.out.println("");
                points += 5;
            }
            else {
                System.out.println("");
                System.out.println("Água! Não acertou em nada.");
                System.out.println("");
            }
        }

        System.out.println("O Jogador 2 terminou com "+points+" pontos.");

        System.out.println("");
        System.out.println("");
        System.out.println("Fim de jogo - O tabuleiro:");

        for(int i=0; i<array.length;i++) {

            for(int j=0; j<array[0].length; j++) {
                System.out.print(array[i][j]);
            }

            System.out.println("");
        }
    }
}