
public class MyStringTandemTester {
    public static void main(String[] args) {
        String str1 = "nanonano";
        String str2 = "nanosnano";
        String str3 = "nanonamo";

        System.out.println("La stringa " + str1 + " e' tandem? " + MyStringTandem.tandem(str1));
        System.out.println("Atteso: true");

        System.out.println("La stringa " + str2 + " e' tandem? " + MyStringTandem.tandem(str2));
        System.out.println("Atteso: false");

        System.out.println("La stringa " + str3 + " e' tandem? " + MyStringTandem.tandem(str3));
        System.out.println("Atteso: false");
    }
}
