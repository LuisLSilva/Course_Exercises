package k_estruturas_classes;



public class Classes5_5 extends Classes8_0{

    private String nome;
    public Classes5_0 objecto_501;
    private int idade;
    private long telefone;
    private char sexo;


    public Classes5_5(String nome, Classes5_0 object, int idade, long telefone, char sexo) {
        this.nome = nome;
        this.objecto_501 = object;
        this.idade = idade;
        this.telefone = telefone;
        this.sexo = sexo;
    }

    public String getNome() {
        return nome;
    }

    public Classes5_0 getCurso() {
        return objecto_501;
    }

    public int getIdade() {
        return idade;
    }

    public long getTelefone() {
        return telefone;
    }

    public char getSexo() {
        return sexo;
    }

    public void imprimirDados() {
        System.out.println("Nome:"+this.nome);
        System.out.println("Curso:"+this.objecto_501.getNome());
        System.out.println("Idade:"+this.idade);
        System.out.println("Telefone:"+this.telefone);
        System.out.println("Sexo:"+this.sexo);
    }

    public static void main(String[] args) {

        Classes5_0 objecto_501 = new Classes5_0("C++", "Programação", 100);

        Classes5_5 objecto_551 = new Classes5_5("Paulo da Silva", objecto_501, 30, 210000000, 'M' );
        Classes5_5 objecto_552 = new Classes5_5("Joana Amaral", objecto_501, 22, 230000000, 'F');

        //Chamada do método que imprime dados do formando
        objecto_551.imprimirDados();
        System.out.println();
        objecto_552.imprimirDados();
        System.out.println();

        System.out.println(objecto_551.getNome()+" e "+ objecto_552.getNome()+ " fazem o mesmo curso? "+objecto_501.faco_o_mesmo_curso_que(objecto_552));

    }
}

