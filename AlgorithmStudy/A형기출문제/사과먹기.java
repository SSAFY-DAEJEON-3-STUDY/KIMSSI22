package A형_기출문제;

import java.util.Scanner;

public class 사과먹기 {
	static int [] x;
	static int [] y;
	static int nx, ny;
	static int cnt;
	static int idx;
	static int head; //0이면 오른쪽, 1이면 아래, 2면 왼쪽, 3은 위

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		for (int tc = 1; tc < T+1; tc++) {
			int n = sc.nextInt();
			int [][] arr = new int [n][n];
			x = new int[11];
			y = new int[11];
			nx = 0;
			ny = 0;
			cnt = 0;
			idx = 0;
			head = 0;
			
			for (int i = 0; i < n; i++) {
				for (int j = 0; j < n; j++) {
					arr[i][j] = sc.nextInt();
					if(arr[i][j] > 0) {
						x[arr[i][j]] = j;
						y[arr[i][j]] = i;
						idx++;
					}
				}
			}
			
			for(int i = 1; i < idx+1; i++) {
				int targetX = x[i];
				int targetY = y[i];
				apple(targetX, targetY);
			}
			
			System.out.println("#" + tc + " " + cnt);
		}
		
	}
	
	private static void apple(int x, int y) {
		if(head == 0) {
			if(nx < x && ny < y) cnt += 1;
			else if(nx < x && ny > y) cnt += 3;
			else if(nx > x && ny > y) cnt += 3;
			else if(nx > x && ny < y) cnt += 2;
		}
		else if(head == 1) {
			if(nx < x && ny < y) cnt += 3;
			else if(nx < x && ny > y) cnt += 3;
			else if(nx > x && ny > y) cnt += 2;
			else if(nx > x && ny < y) cnt += 1;
		}
		else if(head == 2) {
			if(nx < x && ny < y) cnt += 3;
			else if(nx < x && ny > y) cnt += 2;
			else if(nx > x && ny > y) cnt += 1;
			else if(nx > x && ny < y) cnt += 3;
		}
		else if(head == 3) {
			if(nx < x && ny < y) cnt += 2;
			else if(nx < x && ny > y) cnt += 1;
			else if(nx > x && ny > y) cnt += 3;
			else if(nx > x && ny < y) cnt += 3;
		}
		
		head = cnt % 4;
		nx = x;
		ny = y;
	}
}
