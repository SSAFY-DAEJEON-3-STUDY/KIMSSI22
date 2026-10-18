package study;

import java.util.Scanner;

public class 풍선터트리기dp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		for (int tc = 1; tc < T+1; tc++) {
			int n = sc.nextInt();
			int [] num = new int [n+2];
			num[0] = 1;
			num[n+1] = 1;
			
			for (int i = 1; i < n+1; i++) {
				num[i] = sc.nextInt();
			}
			
			long[][] dp = new long[n+2][n+2];
			
			for (int gap = 2; gap < n+2; gap++) {
				for (int start = 0; start + gap < n+2; start++) {
					int end = start + gap;
					
					for (int k = start+1; k < end; k++) {
						long score = dp[start][k] 
									+ dp[k][end]
									+ (long) num[start] * num[k] * num[end];
						
						dp[start][end] = Math.max(dp[start][end], score);
					}
				}
			}
			
			System.out.println("#" + tc + " " + dp[0][n+1]);
			
		}

	}

}
