/*Sviluppare un programma per la gestione delle prenotazioni ad un concerto. Si consideri la classe Cliente
avente come variabili d’istanza nome (stringa) e cognome (stringa). Si assuma siano gi`a disponibili i metodi
d’accesso ed un costruttore per la classe Cliente (non sviluppare tale codice). Se dovesse servire un altro
metodo nella classe Cliente deve essere sviluppato il suo codice.
Sviluppare la seguente classe:
public class Concerto{
private Cliente[] posti;
private int numClienti;
private static final int MAX_POSTI = 10;
private ArrayList<Cliente> inAttesa;
public Concerto(){...}
private int indiceClienteAttesa(String unNome, String unCognome){...}
private int indiceClientePosti(String unNome, String unCognome){...}
public void aggCliente(String nome, String cognome){...}
public void rimuoviClienteAttesa(String nome, String cognome, char c){...}
public ArrayList<Cliente> statistica(char ch1, char ch2){...}
public int contaClienti(int p){...}
}
L’array posti `e un’array parzialmente riempito con numero massimo di clienti specificato da MAX POSTI e con numero
di clienti eﬀettivi specificati da numClienti.
Il metodo indiceClienteAttesa restituisce l’indice, nell’arraylist inAttesa, del cliente con il nome e il cognome spec-
ificati o -1 se tale cliente non `e presente. Non sviluppare il codice del metodo indiceClienteAttesa.
Il metodo indiceClientePosti restituisce l’indice, nell’array posti, del cliente specificato o -1 se esso non `e presente.
Il metodo aggCliente inserisce un nuovo cliente (se non esiste gi`a) nell’array posti se c’ `e posto altrimenti lo in-
serisce nell’arraylist inAttesa in fondo alla lista.
Il metodo rimuoviClienteAttesa elimina il cliente con il nome e il cognome specificati se `e presente nella lista inAttesa e se il suo nome finisce con il carattere specificato.
Il metodo statistica restituisce la lista dei clienti nel sistema (cio`e nell’arraylist inAttesa e nel array posti) con nome che
inizia con il primo carattere fornito come parametro e che finisce con il secondo carattere fornito come parametro.
Il metodo contaClienti restituisce il numero di clienti presenti nel sistema (cio`e nell’arraylist inAttesa e nel array
posti) con cognome che ha lunghezza uguale al valore fornito come parametro. Sviluppare il costruttore e i
metodi richiesti della classe Concerto nell’ordine in cui sono indicati. */



import java.util.ArrayList;

public class Concerto {
    private Cliente[] posti;
    private int numClienti;
    private static final int MAX_POSTI = 10;
    private ArrayList<Cliente> inAttesa;

    public Concerto() {
        inAttesa = new ArrayList<Cliente>();
    }

    // Metodo non da sviluppare per specifica (ma richiamato sotto)
    private int indiceClienteAttesa(String unNome, String unCognome) { /* ... */ return -1; }

    private int indiceClientePosti(String unNome, String unCognome) {
        int result = -1;
        for (int i = 0; i < numClienti; i++) {
            if (posti[i].getNome().equalsIgnoreCase(unNome) &&
                posti[i].getCognome().equalsIgnoreCase(unCognome)) {
                result = i;
            }
        }
        return result;
    }

    public void aggCliente(String nome, String cognome) {
        // Verifica se il cliente è già presente in uno dei due elenchi
        if (indiceClientePosti(nome, cognome) != -1 || indiceClienteAttesa(nome, cognome) != -1) {
            return;
        }

        Cliente nuovo = new Cliente(nome, cognome);
        if (numClienti < MAX_POSTI) {
            posti[numClienti] = nuovo;
            numClienti++;
        } else {
            inAttesa.add(nuovo);
        }
    }

    public void rimuoviClienteAttesa(String nome, String cognome, char c) {
        int idx = indiceClienteAttesa(nome, cognome);
        if (idx != -1) {
            String nomeCliente = inAttesa.get(idx).getNome();
            // Controllo se l'ultimo carattere del nome è uguale a c
            if (nomeCliente.charAt(nomeCliente.length() - 1) == c) {
                inAttesa.remove(idx);
            }
        }
    }

    public ArrayList<Cliente> statistica(char ch1, char ch2) {
        ArrayList<Cliente> lista = new ArrayList<Cliente>();

        // Controllo nell'array posti
        for (int i = 0; i < numClienti; i++) {
            String nome = posti[i].getNome();
            if (nome.charAt(0) == ch1 && nome.charAt(nome.length() - 1) == ch2) {
                lista.add(posti[i]);
            }
        }

        // Controllo nell'ArrayList inAttesa
        for (int i = 0; i < inAttesa.size(); i++) {
            String nome = inAttesa.get(i).getNome();
            if (nome.charAt(0) == ch1 && nome.charAt(nome.length() - 1) == ch2) {
                lista.add(inAttesa.get(i));
            }
        }
        return lista;
    }

    public int contaClienti(int p) {
        int contatore = 0;

        // Conteggio nell'array posti
        for (int i = 0; i < numClienti; i++) {
            if (posti[i].getCognome().length() == p) {
                contatore++;
            }
        }

        // Conteggio nell'ArrayList inAttesa
        for (int i = 0; i < inAttesa.size(); i++) {
            if (inAttesa.get(i).getCognome().length() == p) {
                contatore++;
            }
        }
        return contatore;
    }
}
