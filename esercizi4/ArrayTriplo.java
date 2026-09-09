public class ArrayTriplo {

    public static boolean triplo(int[] myArray) {
        // Un array triplo deve avere una lunghezza multiplo di 3.
        // Se non è così, possiamo restituire subito false.
        if (myArray.length % 3 != 0) {
            return false;
        }

        // CICLO ESTERNO: prende un elemento alla volta da controllare
        for (int i = 0; i < myArray.length; i++) {
            int elementoCorrente = myArray[i];
            int conteggio = 0;

            // CICLO INTERNO: conta quante volte l'elementoCorrente appare in tutto l'array
            for (int j = 0; j < myArray.length; j++) {
                if (myArray[j] == elementoCorrente) {
                    conteggio++;
                }
            }

            // Se il numero di apparizioni non è esattamente 3, l'array non è triplo
            if (conteggio != 3) {
                return false;
            }
        }

        // Se abbiamo controllato tutti gli elementi e tutti appaiono 3 volte
        return true;
    }
}
