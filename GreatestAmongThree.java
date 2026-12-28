package BASICPGMS;
import java.util.*;
public class GreatestAmongThree {

	public static void main(String[] args) {
		Scanner g = new Scanner(System.in);
		int a,b,c;
		System.out.println("Enter the three numbers :");
		a = g.nextInt();
		b = g.nextInt();
		c = g.nextInt();
		if(a>b&&a>c) {
			System.out.printf("a=%d is grater than b=%d and c=%d",a,b,c);
		}
		else if(b>c) {
			System.out.printf("b=%d is grater than a=%d and c=%d",b,a,c);
		}
		else
			System.out.printf("c=%d is grater than b=%d and a=%d",c,b,c);
	}

}
