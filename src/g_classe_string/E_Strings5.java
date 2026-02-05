package g_classe_string;


public class E_Strings5 {

    public static void ordena_strings(String valores[], int size) {
        for(int i=0; i<size-1; i++) {
            for(int j = i+1; j<size; j++) {
                if(valores[i].length()>((valores[j].length()))) {
                    String aux = valores[i];
                    valores[i] = valores[j];
                    valores[j] = aux;

                }
            }
        }
    }

    public static void mostra_strings(String nomes[], int size) {
        for (int i = 0; i<size; i++) {
            System.out.println(nomes[i]);
        }
    }

    public static void main(String[] args) {
        String nomes[]= {"Joana", "Pedro","Zulmira","Xavier", "Ana", "Bruna"};
        ordena_strings(nomes,6);
        mostra_strings(nomes,6);

    }
}
