
public class CalendarTester
{
	public static void main(String[] args)
	{
		Calendar cal = new Calendar(20,11,2020);
		cal.update(7);
		System.out.printf("%d/%d/%d \n", cal.getDay(), cal.getMonth(), cal.getYear());
		System.out.println("expected: 27/11/2020");

	}
}
