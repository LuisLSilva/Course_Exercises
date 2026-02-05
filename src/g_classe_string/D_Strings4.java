package g_classe_string;

public class D_Strings4 {

    public static void main(String[] args) {
        String al_maiusculas = "ALTA LOGICA";
        String al_minusculas = "alta logica";
        String al = "Alta Logica";

        System.out.println("ALTA LOGICA == alta logica? " + (al_maiusculas == al_minusculas));
        System.out.println("ALTA LOGICA == alta logica? " + al_maiusculas.equals(al_minusculas));
//		System.out.println("ALTA LOGICA > alta logica?" + (al_maiusculas > al_minusculas));
//		System.out.println("ALTA LOGICA != alta logica?" + (al_maiusculas |= al_minusculas));
//		System.out.println("posicoes 0 e 1")+ al_maiusculas[0]+ al_maiusculas[1];

        al+="!!!!";

        System.out.println("al");

        String a12 = al;

        System.out.println(a12);

        System.out.println(al_maiusculas.equals(al_minusculas));
        System.out.println(al.equals(a12));

    }
}
