package fundamentals;

public class NetAmountIncludeTax {
	public static void main(String[] args) {
		double basicSalary=85000;
		System.out.println("Hima Salary Basic Salary"+basicSalary);
		double ta= basicSalary * 0.15;
		double Da =basicSalary * 0.20;
		double hra =basicSalary * 0.18;
		
		
		double GrossAmount=(basicSalary+ta+Da+hra);
		
		System.out.println("Gross Amount basicSalary +ta+Da+hra: "+GrossAmount);
		double pf=basicSalary* 0.20;
		double tax =basicSalary*0.25;
		
		double netAmount=GrossAmount-(pf+tax);
		System.out.println("netAmount :"+netAmount);
		
		
		
		
	}

}
