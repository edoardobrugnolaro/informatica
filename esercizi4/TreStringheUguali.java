

public class TreStringheUguali {

    public static boolean treStringheUguali(String s) {
        int n = s.length();

        // 1. Se la lunghezza non è multiplo di 3, non può essere formata da 3 parti uguali
        if (n == 0 || n % 3 != 0) {
            return false;
        }

        // 2. Calcoliamo quanto è lunga una singola parte
        int len = n / 3;

        // 3. Usiamo un ciclo per confrontare i caratteri
        // Confrontiamo la prima parte con la seconda e con la terza contemporaneamente
        for (int i = 0; i < len; i++) {
            char carattereParte1 = s.charAt(i);
            char carattereParte2 = s.charAt(i + len);
            char carattereParte3 = s.charAt(i + 2 * len);

            // Se i caratteri nelle stesse posizioni delle tre parti sono diversi
            if (carattereParte1 != carattereParte2 || carattereParte1 != carattereParte3) {
                return false;
            }
        }

        // Se il ciclo finisce senza "errori", le tre parti sono identiche
        return true;
    }
}



/*
Esercizio n.4 Tema d'Esame 11/07/2017

Implementare un metodo statico

  public static boolean treStringheUguali(String s)

che restituisce true se la stringa s e'
data dalla *** concatenazione di tre stringhe uguali**
e false altrimenti.

Ad esempio,
per la stringa apeapeape viene restituito true,
per la stringa apiapo viene restituito false

0 1 2 3 4 5 6 7 8
a p e a p e a p e
*/
