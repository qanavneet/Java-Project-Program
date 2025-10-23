package homeAssigment23Oct;

public class PalindromNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num=121;
		
		// Rev used for remove starting and end zero remove it
		int rev=0;
		
		while(num !=0)
		{
		int digit = num % 10;
		rev=rev*10+digit;
		num = num/10;
		//System.out.print(digit);
		}
		System.out.println(rev);
		
		if (rev==num)
		{
			System.out.println("Number is  not palindrom");
		}
		else {
			System.out.println("Number is not Palindrom");
		}


	}

}
