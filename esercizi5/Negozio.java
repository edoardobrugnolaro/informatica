/*
	Esercizio 2 - Tema d'esame 15/02/2022


Un negozio desidera creare un software per la gestione dei clienti e dei relativi acquisti.

Si assuma una classe Cliente, avente come variabili d’istanza nome (stringa) e
una classe Acquisto, avente come variabili d’istanza
codice (intero) del prodotto acquistato, prezzo (intero) e un riferimento al relativo cliente.

Si assumano per le precedenti classi i relativi metodi d’accesso, metodi di modifica
e un costruttore, senza svilupparne il codice.

Implementare i metodi della seguente classe. Notare che il costruttore e alcuni metodi
non vanno implementati come chiaramente specificato sotto.

public class Negozio{
 private ArrayList<Cliente> clienti;
 private ArrayList<Acquisto> acquisti;
 public Negozio(){…} //DA NON SVILUPPARE
 private int indiceCliente(String unNome){…} // DA NON SVILUPPARE
 private int indiceAcquisto(int unCodice){…}
 public void aggCliente(String unNome) {…} //DA NON SVILUPPARE
 public void aggAcquisto(int unCodice, int unPrezzo, String unNome){…}
 public int spesaTotale(String unNome){…}
 public Cliente statistica(){…}
}

Il metodo indiceCliente (da non scrivere) restituisce
l'indice nell'ArrayList clienti del cliente con il nome specificato o
-1 se esso non è presente.

Il metodo indiceAcquisto restituisce l’indice nell’ArrayList acquisti del prodotto
acquistato con il codice specificato o -1 se non è presente.

Il metodo aggCliente(da non scrivere) inserisce un nuovo cliente nell’ArrayList clienti,
evitando di inserire duplicati.

Il metodo aggAcquisto inserisce un nuovo acquisto nell’ArrayList acquisti,
con il codice e il prezzo specificati e con un riferimento al cliente con il nome specificato,
evitando di inserire duplicati.

Il metodo spesaTotale restituisce la somma dei prezzi di tutti i prodotti acquistati
dal cliente specificato o -1 se tale cliente non è presente.

Il metodo statistica restituisce uno dei clienti con la massima spesa totale.
Si assuma che ci sia almeno un cliente nell’ArrayList clienti.

Sviluppare i metodi richiesti nell’ordine in cui sono indicati.

*/

import java.util.ArrayList;

public class Negozio{
 private ArrayList<Cliente> clienti;
 private ArrayList<Acquisto> acquisti;
 public Negozio(){
	clienti = new ArrayList<Cliente>();
	acquisti = new ArrayList<Acquisto>();

 }
 private int indiceCliente(String unNome){
	for (int i = 0; i<clienti.size; i++){
		if(clienti.get(i).getNome().equals(unNome))
			return i;
	}
	return -1;
 }
 private int indiceAcquisto(int unCodice){
	for (int i = 0; i<acquisti.size; i++){
		if(acquisti.get(i).getCodice().equals(unCodice))
			return i;
	}
	return -1;
 }

 public void aggCliente(String unNome){
	if( indiceCliente(unNome) == -1){
		Cliente nuovoCliente = new Cliente(unNome);
		clienti.add(nuovoCliente);
	}

 }
 public void aggAcquisto(int unCodice, int unPrezzo, String unNome){
	if( indiceAcquisto(unCodice) == -1){
		if( indiceCliente(unNome) == -1)
			aggCliente(unNome);
		Acquisto nuovoAcquisto = new Acquisto(unCodice, unPrezzo, clienti.get(indiceCliente(unNome)));
		acquisti.add(nuovoAcquisto);
	}
 }
 public int spesaTotale(String unNome){
	if(indiceCliente(unNome) == -1)
		return -1;
	int spesa = 0;
	for(int i=0, i<acquisti.size, i++){
		if(acquisti.get(i).getCliente().getNome().equals(unNome)){
			spesa = sp0000000000000000esa + acquisti.get(i).getPrezzo();
		}
	}
	return spesa;
 }
 public Cliente statistica(){…}
}


