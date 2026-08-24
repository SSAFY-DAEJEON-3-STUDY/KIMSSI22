import java.util.Scanner;
import java.io.FileInputStream;

class Solution
{
	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		int T;
		T=sc.nextInt();

		for(int test_case = 1; test_case <= T; test_case++)
		{
			String input = sc.next();
			char[] two = input.toCharArray();
			String input2 = sc.next();
			char[] three = input2.toCharArray();
			
			outer:
			for(int i = 0; i < two.length; i++) {
				char temp [] = two.clone();
				if(temp[i] == '0') {
					temp[i] = '1';
				}
				else {
					temp[i] = '0';
				}
				
				for (int j = 0; j < three.length; j++) {
					char temp2 [] = three.clone();
					if(temp2[j] == '0') {
						temp2[j] = '1';
					}
					else if(temp2[j] == '1'){
						temp2[j] = '2';
					}
					else if(temp2[j] == '2'){
						temp2[j] = '0';
					}
					int numTwo = Integer.parseInt(new String(temp), 2);
					int numThree = Integer.parseInt(new String(temp2), 3);

					if(numTwo == numThree) {
						System.out.println("#"+test_case+" "+ numTwo);
						break outer;
					}
					
					if(temp2[j] == '0') {
						temp2[j] = '1';
					}
					else if(temp2[j] == '1'){
						temp2[j] = '2';
					}
					else if(temp2[j] == '2'){
						temp2[j] = '0';
					}
					numTwo = Integer.parseInt(new String(temp), 2);
					numThree = Integer.parseInt(new String(temp2), 3);

					if(numTwo == numThree) {
						System.out.println("#"+test_case+" "+ numTwo);
						break outer;
					}
				}
			}
		}
	}
}
