package A형_기출문제;

import java.util.Scanner;

public class 화분 {
	
	static int maxPot, n, p;
	static int [] Apot, Bpot;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		for (int tc = 1; tc < T+1; tc++) {
			n = sc.nextInt();
			p = sc.nextInt();
			
			Apot = new int [n];
			Bpot = new int [n];
			
			for (int i = 0; i < n; i++) {
				Apot[i] = sc.nextInt();
			}
			
			for (int i = 0; i < n; i++) {
				Bpot[i] = sc.nextInt();
			}
			
			maxPot = 0;
			dfs(0, 0, 0);
			
			System.out.println("#" + tc + " " + maxPot);
		}

	}
	
	private static void dfs(int idx, int num, int h) {
		//현재 몇번 화분까지 왔는지, 전에 쓴게 1번 비료인지 2번 비료인지 0은 처음, 화분 높이
		
		if(idx == n) {
			if(h > maxPot) {
				maxPot = h;
			}
			
			return;
		}
		
		//1번 비료 쓰기
		if(num == 1) {
			dfs(idx+1, 1, h + Apot[idx] - p);
		}else {
			dfs(idx+1, 1, h + Apot[idx]);
		}
			
		//2번 비료 쓰기
		if(num == 2) {
			dfs(idx+1, 2, h + Bpot[idx] - p);
		}else {
			dfs(idx+1, 2, h + Bpot[idx]);
		}
		
	}

}
