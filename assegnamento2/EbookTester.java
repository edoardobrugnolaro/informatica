public class EbookTester {
    public static void main(String[] args){
        Ebook ebook = new Ebook(20, 70);

        int numeroPagine = ebook.getPagine();
        System.out.print("Il numero iniziale di pagine e': ");
        System.out.println(numeroPagine);

        double dimensioneEbook = ebook.getDimensione();
        System.out.print("La dimensione iniziale e': ");
        System.out.println(dimensioneEbook);

        System.out.print("La dimensione media per pagina e': ");
        System.out.println(ebook.dimensioneMediaPagina());

        ebook.aggiungiPagine(5);

        System.out.print("Il numero di pagine nuovo con aggiunta e': ");
        System.out.println(ebook.getPagine());

        ebook.rimuoviPagine(3);

        System.out.print("Il numero di pagine nuovo con rimozione e': ");
        System.out.println(ebook.getPagine());

        ebook.setDimensione(75);

        System.out.print("La dimensione nuova e': ");
        System.out.println(ebook.getDimensione());

        System.out.print("La nuova dimensione media per pagina e': ");
        System.out.println(ebook.dimensioneMediaPagina());

        System.out.print("Lo spazio rimanente e': ");
        System.out.println(ebook.spazioRimanente(0.75));
    }
}
