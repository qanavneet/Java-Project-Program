package homeAssigment23Oct;

public class CountDigitNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num = 98741250;
		int count=0;
		
		while (num !=0)
		{
			num= num/10;	
			
		// To divide the number and mark count +1 value into count; count already assign zero;
			count=count+1;
			
		}
		System.out.println(count);

	}

}
