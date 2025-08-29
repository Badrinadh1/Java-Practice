
package fundamentals;

public class SwaptwonumberwithTemp {
	public static void main(String[] args) {
	int a=20;
	int b=30;
	
	System.out.println("before Swapping numbers a:"+a+"b: "+b);	
	int temp;	
	temp=a;
	a=b;
	b=temp;
	System.out.println("After Swapping a:"+a+"b:"+b);
}
}