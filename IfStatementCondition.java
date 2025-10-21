package firstpackage;

public class IfStatementCondition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// declaration the all three subject marks
		
		int English = 10;
		int Maths = 30;
		int Science = 11;
		
		// Calculate the Average marks
		
		int Total = English + Maths + Science;	
		
		System.out.println("Total Three Marks Calculation " + Total);
		
		// Calculate the Percentage
		
		float Percentage = Total/3f;
		
		System.out.println("Total Three Marks Percentage " + Percentage);
		
		// Print the Grade of Percentage
		
		if (Percentage >=90)
		{
			System.out.print("Grade A+");
			System.out.println("Excellent performance!");
		}
		
		else if (Percentage>=75)
		{
			System.out.println("Grade A");
			System.out.println("Keep improving.");
			
		}
		else if (Percentage>=60)
		{
			System.out.println("Grade B");
			System.out.println("Keep improving.");
		}
		
		else if (Percentage>=40)
		{
			System.out.println("Grade C");
			System.out.println("Keep improving.");
		}
		
		else
		{
			System.out.println("Fail");
			System.out.println("Please work harder next time.");
		}
		
		// Bonus Check if failed any subject marks less then 35 using Or Operator
		
		if (English <35 || Maths <35   || Science <35) 
		{
			System.out.println("Failed due to low score in at least one subject.");
		}
		
		// Bonus Check if failed any subject marks less then 35 using AND Operator
		
		if (!(English >35 && Maths >35 && Science >35))
		{
			System.out.println("Failed due to low score in at least one subject. Using AND Operator");
		}

	}

}


