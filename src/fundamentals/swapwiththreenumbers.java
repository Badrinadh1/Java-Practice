package fundamentals;

public class swapwiththreenumbers {
	public static void main(String[] args) {
		int a=5;
		int b=4;
		int c=9;
		System.out.println("Before Swapping a: "+a+" b:"+b+" c:"+c);
		int temp;
		temp=a;
		a=c;
		c=b;
		b=temp;
		System.out.println("Before Swapping a: "+a+" b:"+b+" c:"+c);
		
	}

}
