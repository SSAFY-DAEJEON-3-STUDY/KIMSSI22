package study;

import java.util.Scanner;

public class 알고스탁dp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		for (int tc = 1; tc < T+1; tc++) {
			int Ms = sc.nextInt();//예치금
			int Ma = sc.nextInt();//불입금
			
			int n = sc.nextInt();//종목수
			int l = sc.nextInt();//기간
			
			int [][] map = new int [n][l+1];
			
			for (int i = 0; i < n; i++) {
				for (int j = 0; j < l+1; j++) {
					map[i][j] = sc.nextInt();
				}
			}
			
			int money = Ms;
			
			for (int month = 0; month < l; month++) {
				int [] dp = new int [money + 1];
				
				for (int i = 0; i < money+1; i++) {
					dp[i] = i;
				}
				
				for (int i = 0; i < n; i++) {
					int cost = map[i][month];
					int sell = map[i][month+1];
					
					for (int j = cost; j < money+1; j++) {
						dp[j] = Math.max(dp[j], dp[j-cost]+sell);
					}
				}
				
				money = dp[money] + Ma;
			}
			
			int ans = money - (Ms + Ma*l);
			
			System.out.println("#" + tc + " " + ans);
		}

	}

}
