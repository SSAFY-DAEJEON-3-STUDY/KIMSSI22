package A형_기출문제;

import java.util.Scanner;

public class 면접 {
	static int minscore;
	static int n, m, k ;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		for(int tc = 1; tc <= T; tc++) {
			n = sc.nextInt();
			m = sc.nextInt();
			k = sc.nextInt();
			
			minscore = Integer.MAX_VALUE;
			
			dfs(0, 0, 0, 0);
			
			System.out.println("#"+tc+" " +minscore);
		}
	}
	//카운터 얼마나 쌓였는지, 현재 몇번 문제까지 왔는지, 맞힌 정답 수, 누적 점수
	private static void dfs(int counter, int idx, int ans, int score) {
		if(idx == n) {
			if(ans == m && score < minscore) {
				minscore = score;
			}
			return;
		}

		//맞춤
		if(counter+1 == k) {
			counter =0;
			ans++;
			score = 2*(score+1);			
		}
		else {
			counter++;
			ans++;
			score++;			
		}
		
		dfs(counter, idx+1, ans, score);
		
		if(counter == 0) {
			counter = k-1;
			ans--;
			score = (score/2)-1;	
		}
		else {
			counter--;
			ans--;
			score--;			
		}

		//틀림
		dfs(0, idx+1, ans, score);
	}
}
