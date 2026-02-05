package k_estruturas_classes;


public class Classes8_0 {


    private String nome;
    private int idade;
    char sexo;

    public Classes8_0() {

    }

    public Classes8_0(String nome, int idade, char sexo) {
        this.nome = nome;
        this.idade = idade;
        this.sexo = sexo;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public char getSexo() {
        return sexo;
    }

    void imprimirDados() {
        System.out.println("Nome:"+this.getNome());
        System.out.println("Idade:"+this.getIdade());
        System.out.println("Sexo:"+this.getSexo());
    }
}


