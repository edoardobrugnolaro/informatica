/* Esercizio 2: Sistema di Gestione Banca

Una banca deve realizzare un software per la gestione dei propri clienti e delle loro carte di credito.

### Classi fornite

Si assumano le seguenti classi già implementate:

- **Classe `Cliente`:** ha una variabile d'istanza `nominativo` (stringa)
- **Classe `Carta`:** ha come variabili d'istanza `codice` (intero) e `cliente` (riferimento a Cliente)

Per entrambe le classi si assumano i relativi metodi di accesso (getter), modificatori (setter) e un costruttore.

### Classe da implementare

```java
public class Banca {
    private ArrayList<Cliente> clienti;
    private ArrayList<Carta> carte;

    public Banca() {...} // DA NON SCRIVERE
    private int indiceCliente(String unNominativo) {...} // DA NON SCRIVERE
    private int indiceCarta(int unCodice) {...} // DA NON SCRIVERE
    public void aggiungiCliente(String unNominativo) {...}
    public void aggiungiCarta(int unCodice, String unNominativo) {...} // DA NON SCRIVERE
    public void rimuoviCliente(String unNominativo) {...}
    public ArrayList<Carta> lista(String unNominativo) {...}
    public int statistica(char iniziale, char finale) {...}
}
```

### Specifiche dei metodi

#### Metodi helper (DA NON IMPLEMENTARE)

- **`indiceCliente(String unNominativo)`:** restituisce l'indice nell'ArrayList `clienti` del cliente con il nominativo specificato o -1 se non è presente
- **`indiceCarta(int unCodice)`:** restituisce l'indice nell'ArrayList `carte` della carta con il codice specificato o -1 se non è presente
- **`aggiungiCarta(int unCodice, String unNominativo)`:** inserisce una nuova carta nell'ArrayList `carte`, con riferimento al cliente. Se il cliente non è presente, deve essere creato. Non devono mai essere duplicati clienti o carte

#### Metodi da implementare

1. **`aggiungiCliente(String unNominativo)`**
   - Inserisce un nuovo cliente nell'ArrayList `clienti`
   - Non devono essere creati duplicati

2. **`rimuoviCliente(String unNominativo)`**
   - Se il cliente esiste:
     - Prima rimuove dall'ArrayList `carte` tutte le carte associate al cliente
     - Poi rimuove il cliente dall'ArrayList `clienti`

3. **`lista(String unNominativo)`**
   - Restituisce la lista (ArrayList) delle carte di credito del cliente specificato

4. **`statistica(char iniziale, char finale)`**
   - Restituisce il numero di clienti con nominativo che:
     - **inizia** con il carattere specificato come primo parametro
     - **finisce** con il carattere specificato come secondo parametro

### Note

Sviluppare i metodi richiesti nell'ordine in cui sono indicati.
*/

import java.util.ArrayList;

public class Banca {

    private ArrayList<Cliente> clienti;
    private ArrayList<Carta> carte;

    // Costruttore - DA NON IMPLEMENTARE
    public Banca() {
        // Inizializzazione degli ArrayList
    }

    // Metodo helper - DA NON IMPLEMENTARE
    private int indiceCliente(String unNominativo) {
        // Restituisce l'indice del cliente o -1 se non presente
        return -1;
    }

    // Metodo helper - DA NON IMPLEMENTARE
    private int indiceCarta(int unCodice) {
        // Restituisce l'indice della carta o -1 se non presente
        return -1;
    }

    /**
     * Aggiunge un nuovo cliente all'ArrayList clienti.
     * Non crea duplicati.
     *
     * @param unNominativo nominativo del cliente da aggiungere
     */
    public void aggiungiCliente(String unNominativo) {
        // Controllo se il cliente non è già presente
        if (indiceCliente(unNominativo) == -1) {
            // Creo un nuovo cliente
            Cliente nuovoCliente = new Cliente(unNominativo);
            // Lo aggiungo all'ArrayList clienti
            clienti.add(nuovoCliente);
        }
    }

    // Metodo - DA NON IMPLEMENTARE
    public void aggiungiCarta(int unCodice, String unNominativo) {
        // Inserisce una nuova carta
    }

    /**
     * Rimuove un cliente e tutte le sue carte associate.
     *
     * @param unNominativo nominativo del cliente da rimuovere
     */
    public void rimuoviCliente(String unNominativo) {
        // Controllo se il cliente esiste
        if (indiceCliente(unNominativo) != -1) {

            // PASSO 1: rimuovo tutte le carte associate al cliente
            for (int i = 0; i < carte.size(); i++) {
                // Controllo se la carta appartiene al cliente
                if (carte.get(i).getCliente().getNominativo().equals(unNominativo)) {
                    carte.remove(i);
                    i--;  // Decremento i per non saltare elementi dopo la rimozione
                }
            }

            // PASSO 2: rimuovo il cliente dall'ArrayList clienti
            clienti.remove(indiceCliente(unNominativo));
        }
    }

    /**
     * Restituisce la lista delle carte di un cliente.
     *
     * @param unNominativo nominativo del cliente
     * @return ArrayList contenente tutte le carte del cliente
     */
    public ArrayList<Carta> lista(String unNominativo) {
        // Creo un nuovo ArrayList per le carte del cliente
        ArrayList<Carta> out = new ArrayList<Carta>();

        // Scorro tutte le carte
        for (int i = 0; i < carte.size(); i++) {
            // Controllo se la carta appartiene al cliente cercato
            if (carte.get(i).getCliente().getNominativo().equals(unNominativo)) {
                // Aggiungo la carta all'ArrayList di output
                out.add(carte.get(i));
            }
        }

        return out;
    }

    /**
     * Conta i clienti il cui nominativo inizia e finisce con caratteri specificati.
     *
     * @param iniziale carattere iniziale del nominativo
     * @param finale carattere finale del nominativo
     * @return numero di clienti che soddisfano i criteri
     */
    public int statistica(char iniziale, char finale) {
        // Inizializzo il contatore
        int conta = 0;

        // Scorro tutti i clienti
        for (int i = 0; i < clienti.size(); i++) {
            // Ottengo il nominativo del cliente corrente
            String nomeClienteIesimo = clienti.get(i).getNominativo();

            // Controllo il primo e l'ultimo carattere
            if (nomeClienteIesimo.charAt(0) == iniziale &&
                nomeClienteIesimo.charAt(nomeClienteIesimo.length() - 1) == finale) {
                conta++;  // Incremento il contatore
            }
        }

        return conta;
    }
}
