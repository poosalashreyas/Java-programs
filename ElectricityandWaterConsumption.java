package BASICPGMS;
import java.util.*;
public class ElectricityandWaterConsumption {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        int electricity, water;

        System.out.print("Enter monthly electricity consumption (units): ");
        electricity = sc.nextInt();

        System.out.print("Enter monthly water consumption (litres): ");
        water = sc.nextInt();

        if (electricity < 100 && water < 5000) {
            System.out.println("Low Consumption");
        }
        else if ((electricity >= 100 && electricity <= 300) || (water >= 5000 && water <= 10000)) {
            System.out.println("Moderate Consumption");
        }
        else {
            System.out.println("High Consumption");
        }

        sc.close();
	}

}
