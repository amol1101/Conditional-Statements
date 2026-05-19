//check number is div by 3 not 7
import java.util.Scanner;
class Multiplicity  {
	public static void main(String[] args) {
		int num;
		System.out.print("Enter A Year:");
		Scanner scanner =new Scanner(System.in);
		num = scanner.nextInt();
		if(num%3==0 && num%7 !=0){
			System.out.print("Only Div By 3");
		}
		else 
			System.out.print("Not div by only 3");

		//method 2

		if(num%3==0){
			if (num%7==0){
				System.out.print("Number is not Div BY only 7");
			}
			else 
			   Systen.out.print("Number is div By only 3")
		}
	
	}
}