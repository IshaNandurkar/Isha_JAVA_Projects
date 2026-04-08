package MINI_PROJECTS_1;

public class Programmer extends Employee{
	final String Project_id;
	private int completeProjects;
	private int leaves;
	
	public Programmer(String id,String name, double salary,String department, int year, int month, int day){
		super(name,salary,department,year,month,day);
		completeProjects =0;
		Project_id = id;
		leaves = 0;
	}
	
	public void addProject(int x){
		completeProjects = x;
	}
	public void setLeaves(int num){
		this.leaves = num;
	}
	
	@Override
	public double getSalary(){
		double baseSalary = super.getSalary();
		double leaves_pay = (baseSalary/30)*leaves;
		return baseSalary+(completeProjects*1000)-leaves_pay;
	}
	
	public void display(){
		System.out.println("-----------------PAY RECEPIT----------------------");
		System.out.println("Developer ID " + this.Project_id);
		System.out.println("Name : " + super.getName());
		System.out.println("Department : " + super.getDepartment());
		System.out.println("No. of Projects Completed : " + this.completeProjects);
		System.out.println("No. of Leaves(per Month) : " + this.leaves);
		System.out.println("Total Pay : " + getSalary());
		System.out.println("---------------------------------------------------");

	}
}