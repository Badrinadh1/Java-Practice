package fundamentals;

public class SwapwithoutTemp {

	

		public static void main(String[] args) {
			int fno=10,sno=200;
			System.out.println("before swaping ");
			System.out.println(fno+" bb"+sno);
			fno=fno+sno;
			sno=fno-sno;
			fno=fno-sno;  
			
			
			
			System.out.println("after swaping ");
			System.out.println(fno +"  bb  " +sno);
			

		}

	}

