package esercizi4;
import java.util.Arrays;

public class SommaQuadratiTester
{
  public static void main (String[] args)
  {
    SommaQuadrati mySQ = new SommaQuadrati();

    int[] myArray = {2,3,5};

    System.out.println(Arrays.toString(mySQ.sommaQuadrati(myArray)));
    System.out.println("Expected: [4, 13, 38]");

  }
}
