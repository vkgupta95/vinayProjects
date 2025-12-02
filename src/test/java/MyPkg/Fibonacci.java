package MyPkg;

public class Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n1 = 0, n2 = 1, count = 5;

		//System.out.print("Fibonacci: " + n1 + " " + n2);

		for (int i = 2; i < count; i++) {
		  int n3 = n1 + n2;
		  System.out.print("Fibonacci: " + n1 + " " + n2+" " + n3);
		  n1 = n2;
		  n2 = n3;
		}
	}

}
