package fundamentals;
import java.util.Scanner;
public class JioFiberPlan {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("enter the plan amount 699 ");
		int plan= sc.nextInt();
		sc.close();
		System.out.println("You are Gst is 18%");
		 double gstPercentage = 18.0;
		  double gstcost = (plan * gstPercentage)/100;
		  System.out.println("The GST amount"+gstcost);
		  double totalcost=plan + gstcost;
		  System.out.println("The total value cost"+totalcost);
		  
	

	}

}
