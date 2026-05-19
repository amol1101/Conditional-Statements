/*
    Write a Java program to input basic salary of an employee and calculate its Gross salary according to following:
    Basic Salary <= 10000 : HRA = 20%, DA = 80%
    Basic Salary <= 20000 : HRA = 25%, DA = 90%
    Basic Salary > 20000 : HRA = 30%, DA = 95%
*/
import java.util.Scanner;
class SaleryCalc{
	public static void main(String[] args) {
		int salery;
		System.out.print("Enter A Basic Salery:");
		

		Scanner scanner =new Scanner(System.in);
		salery = scanner.nextInt();
		System.out.println("-----------------------------------------");
		System.out.println("Basic Salery:"+ salery);
		double grossSal=0;
		if(salery<=10000){
			grossSal = salery + salery*0.20 + salery*0.80;
			double da = salery*0.20;
			double hra = salery*0.80;
			System.out.println("-----------------------------------------");
			System.out.println("DA:"+da);
			System.out.println("-----------------------------------------");
			System.out.println("HRA:"+hra);
		}
		else if(salery>=10000 && salery<20000){
			grossSal = salery + salery*0.25 + salery*0.90;
			double da = salery*0.25;
			double hra = salery*0.90;
			System.out.println("-----------------------------------------");
			System.out.println("DA:"+da);
			System.out.println("-----------------------------------------");
			System.out.println("HRA:"+hra);}
		if(salery>=20000){
			grossSal = salery + salery*0.30 + salery*0.95;
			double da = salery*0.30;
			double hra = salery*0.95;
			System.out.println("-----------------------------------------");
			System.out.println("DA:"+da);
			System.out.println("-----------------------------------------");
			System.out.println("HRA:"+hra);}
			
		System.out.println("-----------------------------------------");
		System.out.println("GrossSalery:"+grossSal);
		System.out.print("-----------------------------------------");


	}
}