package BASICPGMS;
import java.util.*;
public class EligibilityTOVoteAndDrive {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int age;
		System.out.println("Enter your age :");
		age = sc.nextInt();
		if(age>=18&&age<60) {
			System.out.println("The person is eligible to vote ");
			System.out.println("The person is eligible to apply for a driving license ");
		}
		else if(age>=60)
			System.out.println("The person qualifies as a senior citizen");
		else
			System.out.println("Not Eligible age less than 18");
			

	}

}
