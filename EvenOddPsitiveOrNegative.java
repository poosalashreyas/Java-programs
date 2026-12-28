package BASICPGMS;


import java.util.*;
public class EvenOddPsitiveOrNegative {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a;
		a = sc.nextInt();
		if(a>0)
			System.out.println("Positive number");
		else if(a<0)
			System.out.println("Negative number");
		else
			System.out.println("zero");
		if(a%2==0) {
			System.out.println("Given number is even");
		}
		else
			System.out.println("odd number");
		
		
		
		
	}

}