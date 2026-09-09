/*### Classi fornite

Si assumano le seguenti classi già implementate:

- **Classe `Docente`:** ha una variabile d'istanza `cognome` (stringa)
- **Classe `Progetto`:** ha come variabili d'istanza `codice` (int) e `docente` (riferimento a Docente)

Per entrambe le classi si assumano i relativi metodi di accesso (getter), un setter per il docente del progetto, e un costruttore.

### Classe da implementare

```java
public class ArchivioScuola {
    private ArrayList<Docente> docenti;
    private ArrayList<Progetto> progetti;

    public ArchivioScuola() {...} // NON SCRIVERE IL CODICE
    private int cercaDocente(String unCognome) {...} // NON SCRIVERE IL CODICE
    private int cercaProgetto(int unCodice) {...} // NON SCRIVERE IL CODICE
    public void aggiungiDocente(String unCognome) {...} // NON SCRIVERE IL CODICE
    public void apriProgetto(int unCodice, String unCognome) {...} // DA FARE
    public void progettoConcluso(int unCodice) {...} // DA FARE
    public int contaProgetti(String unCognome) {...} // DA FARE
    public void cambiaResponsabile(String unCognome, String unCognomeNuovo) {...} // DA FARE
}
```

### Specifiche dei metodi

#### Metodi helper (DA NON IMPLEMENTARE)

- **`cercaDocente(String unCognome)`:** restituisce l'indice nell'ArrayList `docenti` del docente con il cognome specificato o -1 se non è presente

- **`cercaProgetto(int unCodice)`:** restituisce l'indice nell'ArrayList `progetti` del progetto con il codice specificato o -1 se non è presente

- **`aggiungiDocente(String unCognome)`:** inserisce un nuovo docente nell'ArrayList `docenti`

#### Metodi da implementare

1. **`apriProgetto(int unCodice, String unCognome)`**
   - Inserisce un nuovo progetto nell'ArrayList `progetti`, con un riferimento al proprio docente nell'ArrayList `docenti`
   - Se il docente non è presente, esso deve essere creato ed aggiunto
   - Non devono mai essere duplicati progetti o docenti

2. **`progettoConcluso(int unCodice)`**
   - Rimuove dall'ArrayList `progetti` il progetto con il codice specificato

3. **`contaProgetti(String unCognome)`**
   - Restituisce il numero di progetti aventi come responsabile il docente specificato, se esso è presente
   - Restituisce -1 se il docente non è presente

4. **`cambiaResponsabile(String unCognome, String unCognomeNuovo)`**
   - Sposta la responsabilità di tutti i progetti del primo docente specificato al secondo docente specificato
   - Opera solo se entrambi i docenti sono presenti

### Note

Sviluppare i metodi richiesti nell'ordine in cui sono indicati.
 */

import java.util.ArrayList;

public class ArchivioScuola {

    private ArrayList<Docente> docenti;
    private ArrayList<Progetto> progetti;

    // Costruttore - DA NON IMPLEMENTARE
    public ArchivioScuola() {
        // Inizializzazione degli ArrayList
    }

    // Metodo helper - DA NON IMPLEMENTARE
    private int cercaDocente(String unCognome) {
        // Restituisce l'indice del cliente o -1 se non presente
        return -1;
    }

    // Metodo helper - DA NON IMPLEMENTARE
    private int cercaProgetto(int unCodice) {
        // Restituisce l'indice del cliente o -1 se non presente
        return -1;
    }

    // Metodo - DA NON IMPLEMENTARE
    public void aggiungiDocente(String unCognome) {
        // Aggiunge un docente se non è già presente
    }

    /**
     * Apre un nuovo progetto e lo assegna a un docente.
     * Se il docente non esiste, lo crea prima.
     * Non crea duplicati.
     *
     * @param unCodice codice del nuovo progetto
     * @param unCognome cognome del docente responsabile
     */
    public void apriProgetto(int unCodice, String unCognome) {
        // Controllo se il progetto non è già presente
        if (cercaProgetto(unCodice) == -1) {

            // Se il docente non esiste, lo aggiungo
            if (cercaDocente(unCognome) == -1) {
                aggiungiDocente(unCognome);
            }

            // Creo il nuovo progetto assegnandogli il docente
            Progetto nuovoProgetto = new Progetto(unCodice, docenti.get(cercaDocente(unCognome)));

            // Aggiungo il progetto all'ArrayList progetti
            progetti.add(nuovoProgetto);
        }
    }

    /**
     * Rimuove un progetto concluso dall'archivio.
     *
     * @param unCodice codice del progetto da rimuovere
     */
    public void progettoConcluso(int unCodice) {
        // Controllo se il progetto esiste
        if (cercaProgetto(unCodice) != -1) {
            // Rimuovo il progetto dall'ArrayList
            progetti.remove(cercaProgetto(unCodice));
        }
    }

    /**
     * Conta i progetti assegnati a un docente.
     *
     * @param unCognome cognome del docente
     * @return numero di progetti del docente, o -1 se il docente non esiste
     */
    public int contaProgetti(String unCognome) {
        // Se il docente non esiste, restituisco -1
        if (cercaDocente(unCognome) == -1) {
            return -1;
        }

        // Inizializzo il contatore
        int conta = 0;

        // Scorro tutti i progetti
        for (int i = 0; i < progetti.size(); i++) {
            // Controllo se il progetto è assegnato al docente cercato
            if (progetti.get(i).getDocente().getCognome().equals(unCognome)) {
                conta++;  // Incremento il contatore
            }
        }

        return conta;
    }

    /**
     * Trasferisce tutti i progetti da un docente a un altro.
     *
     * @param unCognome cognome del docente che cede i progetti
     * @param unCognomeNuovo cognome del docente che riceve i progetti
     */
    public void cambiaResponsabile(String unCognome, String unCognomeNuovo) {
        // Controllo che entrambi i docenti esistano
        if (cercaDocente(unCognome) != -1 && cercaDocente(unCognomeNuovo) != -1) {

            // Scorro tutti i progetti
            for (int i = 0; i < progetti.size(); i++) {
                // Se il progetto è assegnato al primo docente
                if (progetti.get(i).getDocente().getCognome().equals(unCognome)) {
                    // Lo riassegno al nuovo docente
                    progetti.get(i).setDocente(docenti.get(cercaDocente(unCognomeNuovo)));
                }
            }
        }
    }
}
