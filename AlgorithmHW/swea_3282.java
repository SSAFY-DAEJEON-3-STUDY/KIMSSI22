import java.util.Scanner;

class Solution
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		for (int tc = 1; tc < T+1; tc++) {
			int n = sc.nextInt();
			int k = sc.nextInt();
			
			int [] v = new int [n+1];
			int [] c = new int [n+1];
			
			for (int i = 1; i < n+1; i++) {
				v[i] = sc.nextInt();
				c[i] = sc.nextInt();
			}
			
			int [][] dp = new int [n+1][k+1];
			
			for (int i = 1; i < n+1; i++) {
				
				for (int j = 1; j < k+1; j++) {
					if(v[i] <= j) {
						dp[i][j] = Math.max(dp[i-1][j], dp[i-1][j-v[i]] + c[i]);
					}
					else {
						dp[i][j] = dp[i-1][j];
					}
				}
			}
			
			System.out.println("#" + tc + " " + dp[n][k]);

		}
	}
}
