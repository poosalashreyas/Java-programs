package BASICPGMS;
import java.util.*;
public class SimpleCalculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a,b,func;
		a = sc.nextInt();
		b = sc.nextInt();
		System.out.println("Press 1 for Addition");
		System.out.println("Press 2 for Subtracction");
		System.out.println("Press 3 for MUltiplication");
		System.out.println("Press 4 for Division");
		func = sc.nextInt();
		switch(func) {
			case 1:
				System.out.println(a+b);
				break;
			case 2:
				System.out.println(a-b);
				break;
			case 3:
				System.out.println(a*b);
                break;
			case 4:
				System.out.println(a/b);
				break;
		}
}
}