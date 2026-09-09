public class PianoTester {
    public static void main(String[] args){

        Piano mypiano = new Piano(8,6,9);
        double anniNecessari = mypiano.anni(999);
        System.out.printf("Anni di attività: %.2f ", anniNecessari);

    }
}
