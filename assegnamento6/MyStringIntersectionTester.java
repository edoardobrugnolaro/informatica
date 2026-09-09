
public class MyStringIntersectionTester
{
	public static void main(String[] args)
	{
		String primaStr = "ciao mondo";
		String secondaStr = "buonanotte";

		System.out.println(MyStringIntersection.intersection(primaStr,secondaStr));
		System.out.println("atteso: true");

		primaStr = "ciao mondo";
		secondaStr = "bbbkkk";

		System.out.println(MyStringIntersection.intersection(primaStr,secondaStr));
		System.out.println("atteso: false");

	}
}
