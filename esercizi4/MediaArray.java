public class MediaArray{

    public static double[] media(double[] x) {
    double[] risultato = new double[x.length]; // 1. Creazione array
    double sommaAccumulata = 0.0;             // 2. Variabile d'appoggio

    for (int i = 0; i < x.length; i++) {       // 3. Ciclo di scansione
        sommaAccumulata= sommaAccumulata + x[i];               // 4. Aggiornamento somma
        risultato[i] = sommaAccumulata / (i + 1); // 5. Calcolo media progressiva
    }
    return risultato;
}
}










/* Esercizio:   Tipo esame

Si implementi il seguente metodo statico

   public static double[] media (double[] x)

che restituisce un array di double della stessa dimensione dell'array
in ingresso x (l'array di uscita deve dunque essere creato
all'interno del metodo mediante l'operazione new).

Per ciascun valore di i, il metodo deve inserire
   ** nella cella i ** dell'array in uscita ** la media aritmetica ** dei
   primi i elementi dell'array in ingresso x.

Esempio:
per un array di ingresso [2, 7, -6]
l'array di uscita sarà [2, 4.5, 1].

*/
