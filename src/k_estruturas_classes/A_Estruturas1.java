package k_estruturas_classes;

public class A_Estruturas1 {

    String nome;
    int telefone;
    int idade;
    char sexo;

    public A_Estruturas1() {

    }

    public A_Estruturas1(String nome, int tel, int idade, char sexo) {
        this.nome = nome;
        this.telefone = tel;
        this.idade = idade;
        this.sexo = sexo;
    }


    public static void main(String[] args) {
        A_Estruturas1 strut1 = new A_Estruturas1();
        A_Estruturas1 strut2 = new A_Estruturas1("Paulo Soares", 910000000, 35, 'M');

        strut1.nome = "António Costa";
        strut1.telefone = 210000000;
        strut1.idade = 30;
        strut1.sexo = 'M';

        System.out.println(strut1.nome);
        System.out.println(strut2.nome);
    }
}
