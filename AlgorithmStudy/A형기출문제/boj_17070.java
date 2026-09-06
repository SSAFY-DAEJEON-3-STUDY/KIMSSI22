package study;

import java.util.Scanner;

public class 파이프옮기기1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		int arr[][] = new int [n][n];
		int dp[][][] = new int [n][n][3];
		
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				arr[i][j] = sc.nextInt();
			}
		}
		
		dp[0][1][0] = 1;
		
		for (int x = 0; x < n; x++) {
			for (int y = 2; y < n; y++) {
				//벽일때는 넘기기
				if(arr[x][y] == 1) {
					continue;
				}
				
				//가로일때 0
				dp[x][y][0] = dp[x][y-1][0]+dp[x][y-1][2];
				
				//세로일때 1
				if(x > 0) {
					dp[x][y][1] = dp[x-1][y][1]+dp[x-1][y][2];
				}
				
				//대각선일때 2
				if(x>0 && arr[x-1][y] == 0 && arr[x][y-1] ==0) {
					dp[x][y][2] = dp[x-1][y-1][0] + dp[x-1][y-1][1] + dp[x-1][y-1][2];
				}	
			}
		}
		
		System.out.println(dp[n-1][n-1][0] + dp[n-1][n-1][1] + dp[n-1][n-1][2]);

	}
}
