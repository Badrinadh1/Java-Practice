package fundamentals;

public class BankAccount {
	static String Bankname= "Hdfc";
	
	String empName;
	int empId;
	void display() {
		System.out.println("Bankname :"+ Bankname+ "EmpName:"+empName+"empId:"+empId );
	}
	
	
	public static void main(String[] args) {
		BankAccount Ba=new BankAccount();
		
		Ba.empName="badri";
		Ba.empId=1;
		Ba.display();
		
	}
}

