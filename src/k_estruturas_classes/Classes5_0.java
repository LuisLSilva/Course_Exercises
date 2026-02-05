package k_estruturas_classes;


public class Classes5_0 {

    private String nome;
    private String area;
    private double preco;

    public Classes5_0(String nome, String area, double preco) {
        this.nome = nome;
        this.area = area;
        this.preco = preco;
    }

    double getPreco() {
        return preco;
    }

    String getNome() {
        return nome;
    }

    String getArea() {
        return area;
    }


    public void imprimirDados() {
        System.out.println("Nome:"+this.nome);
        System.out.println("Area:"+this.area);
        System.out.println("Preco:"+this.preco);

    }

    boolean faco_o_mesmo_curso_que(Classes5_5 object) {

        return this.getNome() == object.getCurso().nome;
    }
}

