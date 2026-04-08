package MINI_PROJECTS_1;

public class Secretary extends Employee{
	final String Secretary_id;
	private int overtimeHours;
	private int leaves;
	
	public Secretary(String id,String name, double salary,String department, int year, int month, int day){
		super(name,salary,department,year,month,day);
		overtimeHours =0;
		Secretary_id = id;
		leaves = 0;
	}
	public void addOvertimeHours(int Hours){
		overtimeHours = Hours;
	}
	public void setLeaves(int num){
		this.leaves = num;
	}
	@Override
	public double getSalary(){
		double baseSalary = super.getSalary();
		double leaves_pay = (baseSalary/30)*leaves;

		return baseSalary+(overtimeHours*200)-leaves_pay;
	}
	
	public void display(){
		System.out.println("-----------------PAY RECEPIT----------------------");
		System.out.println("Secretary ID " + this.Secretary_id);
		System.out.println("Name : " + super.getName());
		System.out.println("Department : " + super.getDepartment());
		System.out.println("Over Time Hours (Hr) : " + this.overtimeHours);
		System.out.println("No. of Leaves(per Month) : " + this.leaves);
		System.out.println("Total Pay : " + getSalary());
		System.out.println("---------------------------------------------------");

	}
}