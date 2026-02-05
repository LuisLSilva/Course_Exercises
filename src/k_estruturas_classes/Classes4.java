package k_estruturas_classes;


public class Classes4 {

    private String nome;
    private String curso;
    private int idade;
    private long telefone;
    private char sexo;


    public Classes4(String nome, String curso, int idade, long telefone, char sexo) {
        this.nome = nome;
        this.curso = curso;
        this.idade = idade;
        this.telefone = telefone;
        this.sexo = sexo;

    }

    public void imprimirDados() {
        System.out.println("Nome:"+this.nome);
        System.out.println("Curso:"+this.curso);
        System.out.println("Idade:"+this.idade);
        System.out.println("Telefone:"+this.telefone);
        System.out.println("Sexo:"+this.sexo);
    }


    public static void main(String[] args) {

        //Instanciação do objecto umFormando com um constructor
        Classes4 umFormando = new Classes4 ("Paulo da Silva", "Java", 30, 210000000, 'M');

        umFormando.imprimirDados();

    }
}
