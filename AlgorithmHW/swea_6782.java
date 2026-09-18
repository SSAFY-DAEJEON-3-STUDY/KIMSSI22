import java.util.Scanner;

class Solution
{
	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		int T=sc.nextInt();
		for(int test_case = 1; test_case <= T; test_case++)
		{
			long n = sc.nextLong();
			long cnt = 0;
			
			while(n!=2) {
				long a = (long)Math.sqrt(n);

				if(a*a==n){
					n = a;
					cnt++;
				}
				else {
					if(a*a > n) {
						cnt += (a*a - n);
						n += (a*a - n);
					}
					else if(a*a < n) {
						cnt += ((a+1)*(a+1) - n);	
						n += ((a+1)*(a+1) - n);	
					}
				}
			}		
			System.out.println("#" + test_case + " " + cnt);
		}
	}
}
