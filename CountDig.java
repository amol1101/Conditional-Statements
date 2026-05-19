// Count the number of digits in any number
import java.util.Scanner;
class CountDig{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		int num;
		System.out.print("Enter the number : ")
		num = scanner.nextInt();
		int count=0;
		while(num){
			num =num/10;
			count++;
		}
		System.out.print("Number of Digits  : "+ count);

	}
}