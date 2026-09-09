
public class MyStringTandem {
    public static boolean tandem(String s) {

        int n = s.length();
        // Verifica lunghezza pari e maggiore di zero
        if (n == 0 || n % 2 != 0) {
            return false;
        }

        int meta = n / 2;
       // Ciclo per confrontare la prima metà con la seconda
        for (int i = 0; i < meta; i++) {
            if (s.charAt(i) != s.charAt(i + meta)) {
                return false;
            }
        }
        return true;
    }
}
