package forloop;

import java.util.Scanner;

public class primeNumber {
	public static void main(String[]args) {
		System.out.print("Enter Number: ");
		Scanner scn = new Scanner(System.in);
		Integer prm = scn.nextInt();
		boolean isPrime = true;
		for(int i=2;i<prm;i++)
		{
			if(prm%i == 0)
			{
				isPrime = false; 
			}
		}
		if(isPrime == true)
		{
			System.out.println("Prime");
		}
		else
		{
			System.out.println("Not Prime");
		}
	}
}
