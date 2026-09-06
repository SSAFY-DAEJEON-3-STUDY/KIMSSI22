package study;

import java.util.Scanner;

public class 색종이붙이기 {
	static int[][] map = new int [10][10];
	static int[] papercnt = {0,5,5,5,5,5};
	static int ans = Integer.MAX_VALUE;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		for (int i = 0; i < 10; i++) {
			for (int j = 0; j < 10; j++) {
				map[i][j] = sc.nextInt();
			}
		}
		
		dfs(0);
		
		if(ans == Integer.MAX_VALUE) {
			System.out.println(-1);
		}
		else {
			System.out.println(ans);
		}

	}
	
	private static void dfs(int cnt) {
		if(cnt >= ans) {
			return;
		}
		
		int x =0;
		int y =0;
		int check = 0;
		
		//붙일 곳 찾기
		for (int i = 0; i < 10; i++) {
			for (int j = 0; j < 10; j++) {
				if(map[i][j] == 1) {
					x = i;
					y = j;
					check++;
					break;
				}
			}
			if(check != 0) {
				break;
			}
		}
		
		//붙일 곳 없음
		if(check == 0) {
			if(ans > cnt) {
				ans = cnt;
			}
			return;
		}
		
		for(int size = 5; size >=1; size--) {
			//붙일 수 없거나 범위가 넘으면 다음 크기 종이로
			if(papercnt[size] == 0) {
				continue;
			}
			if(x +size > 10 || y +size > 10) {
				continue;
			}
			
			//붙일 수 있는지 확인
			boolean v = true;
			 
			for (int i = x; i < x+size; i++) {

				for (int j = y; j < y+size; j++) {
					if(map[i][j] != 1) {
						v = false;
						break;
					}			
				}
				if(!v) {
					break;
				}
			}
			
			//되면 붙이기
			if(v) {
				for (int i = x; i < x+size; i++) {
					for (int j = y; j < y+size; j++) {
						map[i][j] = 0;
					}
				}
			}
			else {
				continue;
			}
			
			papercnt[size]--;
			
			//다음 붙이기 탐색
			dfs(cnt+1);
			
			//종이 떼기
			for (int i = x; i < x+size; i++) {
				for (int j = y; j < y+size; j++) {
					map[i][j] = 1;
				}
			}
			papercnt[size]++;

		}
	} 
}
