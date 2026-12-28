package BASICPGMS;
import java.util.*;
public class ShoppingCalculator {

	public static void main(String[] args) {
		
		        Scanner scanner = new Scanner(System.in);
		        double purchaseAmount, discountPercentage, discountAmount, finalPayableAmount;

		        System.out.print("Enter the purchase amount: ");
		        purchaseAmount = scanner.nextDouble();

		        discountPercentage = 0.0;
		        if (purchaseAmount < 0) {
		            System.out.println("Invalid purchase amount. Amount cannot be negative.");
		            scanner.close();
		            return;
		        } else if (purchaseAmount < 1000) {
		            discountPercentage = 0.0;
		        } else if (purchaseAmount < 5000) {
		            discountPercentage = 5.0;
		        } else if (purchaseAmount < 10000) {
		            discountPercentage = 10.0;
		        } else {
		            discountPercentage = 15.0;
		        }

		        discountAmount = (purchaseAmount * discountPercentage) / 100.0;
		        finalPayableAmount = purchaseAmount - discountAmount;

		        System.out.println("Shopping Bill Summary");
		        System.out.println("Original Purchase Amount : " + purchaseAmount);
		        System.out.println("Discount Percentage      : " + discountPercentage);
		        System.out.println("Discount Amount          : " + discountAmount);
		        System.out.println("Final Payable Amount     : " + finalPayableAmount);

		        scanner.close();
		    }
		
	

}
