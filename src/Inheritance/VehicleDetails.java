package Inheritance;

import java.util.Scanner;

public class VehicleDetails {
	String brand;
	int speed;
	int wheels;
	
	public void vehicledetail()
	{
		@SuppressWarnings("resource")
		Scanner sc = new Scanner(System.in);
		brand = sc.nextLine();
		speed = sc.nextInt();
		wheels = sc.nextInt();
	}
	public void display()
	{
		System.out.println(brand);
		System.out.println(speed);
		System.out.println(wheels);
	}
}
class car extends VehicleDetails
{
	public static void main(String[] args)
	{
		car cardetails = new car();
		cardetails.vehicledetail();
		cardetails.display();		
	}
}

