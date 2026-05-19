import java.util.Scanner;
class CheckPosNeg{
	public static void main(String[] args) {
		int num;

		Scanner scanner = new Scanner(System.in);

		System.out.print("Enter The Number:");

		num=scanner.nextInt();



// else if is used to avoid Multipe Condition checking
		if(num>0){
			System.out.print("The Number Is Positive");
		}

		else if(num<0){
			System.out.print("The Number Is Negative");	
		}
		else{
			System.out.print("The Number Is Zero");
		}




	}




}