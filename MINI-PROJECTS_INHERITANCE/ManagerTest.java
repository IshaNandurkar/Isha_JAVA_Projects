

// this program demonstrate the concept of inheritance and polymorphism and packages;

package MINI_PROJECTS_1;

import java.util.*;

public class ManagerTest{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Employee Pay Receipt..");
		int flag =1;
		while(flag == 1){
			System.out.println("1. Executive Manager ");
			System.out.println("2. Manager's ");
			System.out.println("3. Programmer's ");
			System.out.println("4. Secretary ");
			System.out.println("5. Exit ");
			
			System.out.print("Enter your Choice : ");
			int ch = sc.nextInt();
			
			switch(ch){
				case 1 : {
					var ceo = new Executive("M2005","Meet",500000,"Google",1987,5,20);
					ceo.setBonus(10000);
					ceo.setStockOptions(25000);
					ceo.setLeaves(5);
					ceo.display();
					break;
				}
				case 2 : {
					var boss1 = new Manager("R5012","Rajesh",80000,"Finance Department",1987,12,15);
					boss1.setBonus(5000);
					boss1.setLeaves(3);
					
					var boss2 = new Manager("M5641","Manish",95000,"Marketing Department",1985,2,25);
					boss2.setBonus(3000);
					boss2.setLeaves(5);
					
					var boss3 = new Manager("S7859","Soham",120000,"Research&Development Department",1999,9,6);
					boss3.setBonus(8000);
					boss3.setLeaves(8);
					
					System.out.print("Enter the Manger ID : ");
					String id = sc.next();
					
					if(id.equals("R5012")) boss1.display();
					else if(id.equals("M5641")) boss2.display();
					else if(id.equals("S7859")) boss3.display();
					else { System.out.println("Invalid ID!!");}
					
					break;
				}
				case 3 : {
					var dev1 =new Programmer("SU5621","Survesh", 50000,"Research&Development Department",1995,3,30);
					dev1.addProject(3);
					dev1.setLeaves(4);
					
					var dev2 =new Programmer("SA8796","Shivam", 50000,"Operations Department",2000,5,30);
					dev2.addProject(3);
					dev2.setLeaves(7);					
					
					System.out.print("Enter the Developer ID : ");
					String id = sc.next();
					
					if(id.equals("SU5621")) dev1.display();
					else if(id.equals("SA8796")) dev2.display();
					else { System.out.println("Invalid ID!!");}
					
					break;
				}
				case 4 : {
					var sec1 = new Secretary("N3698","Nisha",20000,"Finance Department",2000,3,5);
					sec1.addOvertimeHours(5);
					sec1.setLeaves(2);
					
					var sec2 = new Secretary("A4154","Astha",25000,"Marketing Department",2005,12,25);
					sec2.addOvertimeHours(3);
					sec2.setLeaves(0);
					
					System.out.print("Enter the Secretary ID : ");
					String id = sc.next();
					
					if(id.equals("N3698")) sec1.display();
					else if(id.equals("A4154")) sec2.display();
					else { System.out.println("Invalid ID!!");}
					
					break;
				}
				case 5 : {
					System.out.println("Exiting ...");
					flag = 0;
					break;
				}
				default : System.out.println("Invalid Choice !! Try Again "); break;
			}
		}
	}
}