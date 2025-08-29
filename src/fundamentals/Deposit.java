package fundamentals;

public class Deposit {
	public static void main(String[] args) {
		double amount=500000;
		int tenure=5;
		double interest= 6.8;
		
		double InterestAmount= (amount * tenure *interest)/100;
		System.out.println("The interest ammount"+InterestAmount);
		double finalAmount= amount+InterestAmount;
		System.out.println("The Final Amount"+finalAmount);
		
	}

}
