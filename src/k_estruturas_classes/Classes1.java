package k_estruturas_classes;


public class Classes1 {
    //Atributos da classe Formando
    String nome;
    String curso;
    int idade;
    long telefone;
    char sexo;

    public static void main(String[] args) {
        //Instanciação do objecto umFormando
        Classes1 umFormando = new Classes1();

        umFormando.nome = "Paulo da Silva";
        umFormando.curso = "Java";
        umFormando.idade = 30;
        umFormando.telefone = 210000000;
        umFormando.sexo = 'M';

        System.out.println("Nome:"+umFormando.nome);
        System.out.println("Curso:"+umFormando.curso);
        System.out.println("Idade:"+umFormando.idade);
        System.out.println("Telefone:"+umFormando.telefone);
        System.out.println("Sexo:"+umFormando.sexo);

    }
}

