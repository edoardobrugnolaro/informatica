public class TreStringheUgualiTester
{
  public static void main (String[] args)
  {
    TreStringheUguali myCheck = new TreStringheUguali();

    System.out.println(myCheck.treStringheUguali("apeapeape"));
    System.out.println("Expected: true");
    System.out.println(myCheck.treStringheUguali("apeape"));
    System.out.println("Expected: false");
    System.out.println(myCheck.treStringheUguali("apeapeapeape"));
    System.out.println("Expected: false");
    System.out.println(myCheck.treStringheUguali("tommaso"));
    System.out.println("Expected: false");
  }
}
