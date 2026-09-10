package A형_기출문제;

import java.util.Scanner;

public class 산악구조로봇 {
	static int n;
	static int [][] map;
	static boolean [][] v;
	static int shortest;
	static int [] dx = {1, 0, -1, 0};
	static int [] dy = {0, 1, 0, -1};

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		for(int tc = 1; tc < T+1; tc++) {
			n = sc.nextInt();
			map = new int [n][n];
			v = new boolean [n][n];
			shortest = Integer.MAX_VALUE;
			
			for (int i = 0; i < n; i++) {
				for (int j = 0; j < n; j++) {
					map[i][j] = sc.nextInt();
				}
			}
			v[0][0] = true;
			dfs(0, 0, 0);
			
			System.out.println("#" + tc + " " + shortest);
		}
	}
	
	private static void dfs(int x, int y, int cnt) {	
		if(cnt >= shortest) {
			return;
		}
		if(x == n-1 && y == n-1) {
			if(cnt < shortest) {
				shortest = cnt;
			}
			return;
		}
		
		for(int i = 0; i < 4; i++) {
			int nx = x + dx[i];
			int ny = y + dy[i];
			
			if(nx >= 0 && nx <n && ny >= 0 && ny < n && !v[nx][ny]) {
				if(map[x][y] == map[nx][ny]) {
					cnt++;
				}
				else if(map[x][y] < map[nx][ny]) {
					cnt += 2*(map[nx][ny] - map[x][y]);
				}
				v[nx][ny] = true;
				
				dfs(nx, ny, cnt);
				
				if(map[x][y] == map[nx][ny]) {
					cnt--;
				}
				else if(map[x][y] < map[nx][ny]) {
					cnt -= 2*(map[nx][ny] - map[x][y]);
				}
				v[nx][ny] = false;
			}
		}
	}
}
