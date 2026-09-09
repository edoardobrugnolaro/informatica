public class BalancedArray {


    public static boolean isBalanced(int[] a1, int[] a2) {

        if (a1.length != a2.length) {
            return false;
        }

        // 2. Calcoliamo la somma di riferimento (la somma della prima coppia)
        int sommaRiferimento = a1[0] + a2[0];

        // 3. Confrontiamo la somma di tutte le altre coppie con quella di riferimento
        for (int i = 1; i < a1.length; i++) {
            int sommaCorrente = a1[i] + a2[i];

            // Se troviamo anche una sola coppia con somma diversa, non sono bilanciati
            if (sommaCorrente != sommaRiferimento) {
                return false;
            }
        }

        // Se il ciclo termina senza aver trovato differenze, gli array sono bilanciati
        return true;
    }
}

