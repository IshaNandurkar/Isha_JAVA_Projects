package MINI_PROJECTS_1;

public class Executive extends Manager{
	private double stockOptions;
	private int leaves;
	
	public Executive (String id,String name, double salary,String department, int year, int month, int day){
		super(id,name,salary,department,year,month,day);
		double stockOptions =0;
		leaves = 0;
	}
	public void setStockOptions(double amount){
		stockOptions = amount;
	}
	public void setLeaves(int num){
		this.leaves = num;
	}
	
	@Override
	public double getSalary(){
		double baseSalary = super.getSalary();
		double bonus = super.getBonus();
		double leaves_pay = (baseSalary/30)*leaves;
		return baseSalary+ stockOptions - leaves_pay + bonus ;
	}
	
	@Override
	public void display(){
		System.out.println("-----------------PAY RECEPIT----------------------");
		System.out.println("Name : " + super.getName());
		System.out.println("Company_Name : " + super.getDepartment());
		System.out.println("Bonus : " + super.getBonus());
		System.out.println("Stock Option (Amount) : " + this.stockOptions);
		System.out.println("No. of Leaves(per Month) : " + this.leaves);
		System.out.println("Total Pay : " + getSalary());
		System.out.println("---------------------------------------------------");
	}
}