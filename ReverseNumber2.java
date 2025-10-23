package homeAssigment23Oct;

public class ReverseNumber2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num=555;
		
		// Rev used for remove starting and end zero remove it
		int rev=0;
		
		while(num !=0)
		{
		int digit = num % 10;
		rev=rev*10+digit;
		num = num/10;
		//System.out.print(digit);
		}
		System.out.print(rev);

	}

}
