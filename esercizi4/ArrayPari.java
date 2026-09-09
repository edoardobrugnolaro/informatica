public class A {

    public static boolean pari(int[] myArray) {
        // Un array dove ogni elemento appare un numero pari di volte
        // deve avere complessivamente una lunghezza pari.
        if (myArray.length % 2 != 0) {
            return false;
        }

        // CICLO ESTERNO: seleziona ogni elemento dell'array
        for (int i = 0; i < myArray.length; i++) {
            int elementoCorrente = myArray[i];
            int conteggio = 0;

            // CICLO INTERNO: conta quante volte l'elementoCorrente appare in tutto l'array
            for (int j = 0; j < myArray.length; j++) {
                if (myArray[j] == elementoCorrente) {
                    conteggio++;
                }
            }

            // VERIFICA: il conteggio deve essere un numero pari
            // Usiamo l'operatore modulo: se il resto della divisione per 2 non è 0, è dispari.
            if (conteggio % 2 != 0) {
                return false;
            }
        }

        // Se tutti gli elementi sono stati verificati con successo
        return true;
    }
}



/*
Un array di interi si dice pari se ciascuno dei suoi elementi appare un numero pari di volte.Ad
esempio, l’array [30, 1, 1, 30] `e pari, mentre l’array [30, 1, 30, 1, 1] non `e pari, poich`e l’elemento 1
appare un numero dispari di volte. Si implementi un metodo statico public static boolean pari(int[]
myArray) che restituisce true se myArray `e pari, e false altrimenti.
Per risolvere l’esercizio usare due cicli for annidati. Descrivere brevemente a parole il funzionamento del
metodo implementato. */
