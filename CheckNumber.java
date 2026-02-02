import java.util.Scanner;

public class CheckNumber {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a Number :");
		int n = sc.nextInt();
		
		if(n == 0)
			System.out.println("It is a Zero !!");
		if(n>0)
			System.out.println("It is a Positive Number !!");
		if(n<0)
			System.out.println("It is a Negative Number !!");

	}

}
