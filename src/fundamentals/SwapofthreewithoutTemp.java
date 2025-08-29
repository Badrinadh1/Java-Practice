package fundamentals;

public class SwapofthreewithoutTemp {
	public static void main(String[] args) {
		int fno=8;
		int sno=4;
		int tno=9;
		System.out.println("Before Swapping Numbers fno: "+fno+" sno: "+sno+" tno"+tno);
		fno= fno+sno+tno;
		sno=fno-(sno+tno);
		tno=fno-(sno+tno);
		fno=fno-(sno+tno);
		System.out.println("After Swapping Numbers fno: "+fno+" sno: "+ sno+" tno "+tno);
		
		
		
	}

}
