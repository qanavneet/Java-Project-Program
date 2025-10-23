package homeAssigment23Oct;

public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=2367001;
		
		while(num !=0)
		{
		int digit = num % 10;
		num = num/10;
		System.out.print(digit);
		}
				
	}

}
