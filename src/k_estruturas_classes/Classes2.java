package k_estruturas_classes;


public class Classes2 {

    String nome;
    String curso;
    int idade;
    long telefone;
    char sexo;


    public Classes2(String nome, String curso, int idade, long telefone, char sexo) {
        this.nome = nome;
        this.curso = curso;
        this.idade = idade;
        this.telefone = telefone;
        this.sexo = sexo;

    }

    public static void main(String[] args) {

        //Instancia��o do objecto umFormando com um constructor
        Classes2  umFormando = new Classes2 ("Paulo da Silva", "Java", 30, 210000000, 'M');

        System.out.println("Nome:"+umFormando.nome);
        System.out.println("Curso:"+umFormando.curso);
        System.out.println("Idade:"+umFormando.idade);
        System.out.println("Telefone:"+umFormando.telefone);
        System.out.println("Sexo:"+umFormando.sexo);

    }
}
