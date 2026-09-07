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
			int maxGram = 0;
			int n = sc.nextInt();
			int m = sc.nextInt();
			
			int [] gram = new int[n];
			
			for (int i = 0; i < n; i++) {
				gram[i] = sc.nextInt();
			}
			
			for (int i = 0; i < n; i++) {
				for (int j = i+1; j < n; j++) {
					if(gram[i]+gram[j] <= m && gram[i]+gram[j] > maxGram) {
						maxGram = gram[i]+gram[j];
					} 
				}
			}
			
			System.out.print("#"+test_case+" ");
			if(maxGram == 0) {
				System.out.println(-1);
			}
			else {
				System.out.println(maxGram);
			}

		}
	}
}
