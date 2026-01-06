package looping;

import java.util.Scanner;

public class GCD {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		System.out.println("enter 2 numbers");
		int m= scan.nextInt();
		int n= scan .nextInt();
		System.out.println("GCD of " + m + "and" +n + "is");
		while(n!=0) {
			int rem = m%n;
			m=n;
			n= rem;
			
		}
		System.out.println(m);

	}

}
