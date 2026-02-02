import java.util.Scanner;

public class Max {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Three Numbers :");
		int a= sc.nextInt();
		int b= sc.nextInt();
		int c= sc.nextInt();
		
		int max=a;
		if(max<b)
			max=b;
		if(max<c)
			max=c;
		
		System.out.println("Largest Number is : " + max);

	}

}
