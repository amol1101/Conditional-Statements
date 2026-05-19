/*
 Write a Java program to input electricity unit charges and calculate total electricity bill according to the given condition:
    For first 50 units Rs. 0.50/unit
    For next 100 units Rs. 0.75/unit
    For next 100 units Rs. 1.20/unit
    For unit above 250 Rs. 1.50/unit
    An additional surcharge of 20% is added to the bill

*/
import java.util.Scanner;
class ElectricityBill{
	public static void main(String[] args) {
		int unit;
		System.out.print("Enter A Basic Total Unit:");
		Scanner scanner =new Scanner(System.in);
		


		unit = scanner.nextInt();

		System.out.println("-------------------------------------");
		System.out.println("Total Unit:"+unit);
		double Ammount = 0;
		if(unit<=50){
			Ammount = unit*0.25;
			System.out.println("-------------------------------------");
			System.out.println("Per Unit Cost :0.25/unit");
		}
		else if (unit>=50 && unit<=100){
			Ammount = unit*0.75;
			System.out.println("-------------------------------------");
			System.out.println("Per Unit Cost :0.75/unit");
		}
		else if (unit>=100 && unit<250){
			Ammount = unit*1.20;
			System.out.println("-------------------------------------");
			System.out.println("Per Unit Cost :1.20/unit");
		}
		else if(unit>=250 )
			Ammount = unit*1.50;
		System.out.println("-------------------------------------");
			System.out.println("Per Unit Cost :1.50/unit");
		System.out.println("-------------------------------------");
		double final_ammount =  Ammount +Ammount*0.20;
		System.out.println("Total Billing Ammount:"+ final_ammount);
	}
}