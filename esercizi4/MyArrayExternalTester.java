import java.util.Arrays;

public class MyArrayExternalTester{
	public static void main(String[] args){

		int[] a1 = {2, 3, 4};
		int[] ris1 = MyArrayExternal.external(a1);
		System.out.println(Arrays.toString(ris1) + " expected: [12, 8, 6]");

		int[] a2 = {-2, 3};
		int[] ris2 = MyArrayExternal.external(a2);
		System.out.println(Arrays.toString(ris2) + " expected: [3, -2]");

		int[] a3 = {-2, 3, 4, -1};
		int[] ris3 = MyArrayExternal.external(a3);
		System.out.println(Arrays.toString(ris3) + " expected: [-12, 8, 6, -24]");

	}
}
