package BASICPGMS;
import java.util.*;
public class GradingSystem {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int s1,s2,s3,s4,s5,per;
		System.out.println("Enter subject 1 marks:");
		s1 = s.nextInt();
		System.out.println("Enter subject 2 marks:");
		s2 = s.nextInt();
		System.out.println("Enter subject 3 marks:");
		s3 = s.nextInt();
		System.out.println("Enter subject 4 marks:");
		s4 = s.nextInt();
		System.out.println("Enter subject 5 marks:");
		s5 = s.nextInt();
		per = (s1+s2+s3+s4+s5)/5;
		if(per>=90)
			System.out.println("Grade A");
		else if(per>=80)
			System.out.println("Grade B");
		else if(per>=70)
			System.out.println("Grade C");
		else if(per>=60)
			System.out.println("Grade D");
		else if(per>=50)
			System.out.println("Grade E");
		else
			System.out.println("Fail");
		
		s.close();
	}

}
