public class Ebook {
    private int numeroPagine;
    private double dimensioneFile;


    public Ebook(int pagine, double dimensione){
        numeroPagine = pagine;
        dimensioneFile = dimensione;
    }

    public void aggiungiPagine(int nuovePagine){
        numeroPagine = numeroPagine + nuovePagine;
    }

    public void rimuoviPagine(int eliminaPagine){
        numeroPagine = numeroPagine - eliminaPagine;
    }

    public void setDimensione(double nuovaDimensione){
        dimensioneFile = nuovaDimensione;
    }

    public double getDimensione(){
        return dimensioneFile;
    }

    public int getPagine(){
        return numeroPagine;
    }

    public double dimensioneMediaPagina(){
        // double dimensioneMediaPagina = dimensioneFile / numeroPagine;
        // return dimensioneMediaPagina;
        return dimensioneFile / numeroPagine;
    }

    public double spazioRimanente(double compressione){
        int spazioRimanente = 8192;
        double spazioOccupato = dimensioneFile * compressione;
        return spazioRimanente - spazioOccupato;
    }

}


