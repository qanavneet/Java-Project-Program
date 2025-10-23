package homeAssigment23Oct;

public class SumDigitNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num = 222;
		int digi;
		int count=0;
		while (num !=0)
		{
			digi= num%10;
			num= num/10;	
			
		// To save Dividend value into count; count already assign zero;
			count=count+digi;
			
		}
		System.out.println(count);
	}

}
