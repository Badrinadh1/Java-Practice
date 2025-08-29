package fundamentals;

public class Dominos {
	public static void main(String[] args) {
		double onepizza=399.00;
		double twopizza=onepizza+onepizza;
		double discount=20.0;     
		double finalAmount= twopizza * ((100.0- discount) /100);
		System.out.println("The discount amount is "+finalAmount);
		
		
		
	}

}
