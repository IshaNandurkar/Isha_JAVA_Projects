package MINI_PROJECTS_1;

public class Manager extends Employee{
	final String Manager_id;
	private double bonus;
	private int leaves;
	
	public Manager(String id,String name, double salary, String department, int year,int month, int day){
			super(name,salary,department,year,month,day);
			bonus =0;
			Manager_id = id;
			leaves = 0;
	}
	
	public double getSalary(){
		double baseSalary = super.getSalary();
		double leaves_pay = (baseSalary/30)*leaves;
		return baseSalary+bonus-leaves_pay;
	}
	
	public void setBonus(double b){
		this.bonus = b;
	}
	public void setLeaves(int num){
		this.leaves = num;
	}
	public double getBonus(){
		return bonus;
	}
	public void display(){
		System.out.println("-----------------PAY RECEPIT----------------------");
		System.out.println("Manager ID " + this.Manager_id);
		System.out.println("Name : " + super.getName());
		System.out.println("Department : " + super.getDepartment());
		System.out.println("Bonus : " + this.bonus);
		System.out.println("No. of Leaves(per Month) : " + this.leaves);
		System.out.println("Total Pay : " + getSalary());
		System.out.println("---------------------------------------------------");
	}
		
}