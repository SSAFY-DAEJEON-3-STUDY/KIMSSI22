import java.util.Scanner;

class Solution
{
	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		int T;
		T=sc.nextInt();
		
		for(int test_case = 1; test_case <= T; test_case++)
		{
			char [] a = sc.next().toCharArray();
			char [] b = sc.next().toCharArray();
			int eng = 0;
			int [] eng_check = {1,2,0,1,0,0,0,0,0,0,0,0,0,0,1,1,1,1,0,0,0,0,0,0,0,0};
			
			if (a.length != b.length) {
				System.out.println("#" + test_case +" DIFF");
				continue;
			}
			else {
				for(int i = 0; i < a.length; i++) {
					if(eng_check[a[i]-'A']!=eng_check[b[i]-'A']) {
						System.out.println("#" + test_case +" DIFF");
						eng++;
						break;
					}
				}
				if(eng == 0) {
					System.out.println("#" + test_case +" SAME");
				}
			}
			
		}
	}
}
