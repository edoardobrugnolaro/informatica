
public class MyStringIntersection {

    public static boolean intersection(String s1, String s2) {

        for (int i = 0; i < s1.length(); i++) {
            char char1 = s1.charAt(i);

            // Ciclo interno: confronta il carattere corrente con la seconda stringa
            for (int j = 0; j < s2.length(); j++) {
                
                if (char1 == s2.charAt(j)) {
                    return true; // Trovata corrispondenza, esce subito
                }
            }
        }

        // Se i cicli terminano senza aver trovato nulla
        return false;
    }
}
