
//check a given year is Leap year or not

import java.util.Scanner;
class LeapYear  {
	public static void main(String[] args) {
		int year;
		System.out.print("Enter A Year:");
		Scanner scanner =new Scanner(System.in);
		year = scanner.nextInt();

	
/*
			//Method 1
		if(year%400==0){
			System.out.print(year +"is an Century LeapYear..");

		}
		else if(year%100==0){
			System.out.print(year +"is not an Century LeapYear..");

		}
		if(year%4==0){
			System.out.print(year +"is an LeapYear..");

		}
		else
			
			System.out.print(year +"is not an LeapYear..");
*/

		//Method 2

		if(year%400==0 || year%100 !=0 && year%4==0){
			System.out.print(year +" is an LeapYear..");
		}
		else 
			System.out.print(year +" is an not  LeapYear..");



	}
}