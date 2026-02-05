package k_estruturas_classes;


public class Classes8_5 {

    static boolean verifica_idade(Classes8_0 umaPessoa) {

        return umaPessoa.getIdade()>18;
    }

    public static void main(String[] args) {

        Classes5_0 umCurso = new Classes5_0("Photoshop", "Desenho Gráfico", 120);
        Classes5_5 umaFormanda = new Classes5_5("Tania Pereira", umCurso, 24, 210000000, 'F');
        Classes8_0 umaPessoa = new Classes8_0("João Diniz", 16, 'M');

        System.out.println(umaPessoa.getNome()+ " tem mais de 18 anos? ");
        System.out.println((verifica_idade(umaPessoa)? "Sim":"Não"));

        System.out.println();

        System.out.println(umaFormanda.getNome()+ " tem mais de 18 anos? ");
        System.out.println((verifica_idade(umaFormanda)? "Sim":"Não"));

    }
}
