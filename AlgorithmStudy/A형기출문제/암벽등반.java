package study;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class 암벽등반 {
	static int n, m, startx, starty, endx, endy;
	static int [][] map;
	
	static int [] dx = {0, 0};
	static int [] dy = {-1, 1};

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		for (int tc = 1; tc < T+1; tc++) {
			n = sc.nextInt();
			m = sc.nextInt();
			
			map = new int [n][m];
			
			for (int i = 0; i < n; i++) {
				for (int j = 0; j < m; j++) {
					map[i][j] = sc.nextInt();
					if(map[i][j] == 2) {
						startx = i;
						starty = j;
					}
					if(map[i][j] == 3) {
						endx = i;
						endy = j;
					}
				}
			}
			
			int ans = 1;
			while(!bfs(ans)) {
				ans++;
			}
			
			System.out.println("#" + tc + " " + ans);
		}

	}
	
	private static boolean bfs(int limit) {
		boolean [][] v = new boolean [n][m];
		Queue<int []> q = new LinkedList<>();
		
		int [] temp = {startx, starty};
		q.offer(temp);
		v[startx][starty] = true;
		
		while(!q.isEmpty()) {
			int [] now = q.poll();
			
			int x = now[0];
			int y = now[1];
			
			if(map[x][y] == 3) {
				return true;
			}
			
			for (int i = 0; i < 2; i++) {
				int nx = x+ dx[i];
				int ny = y+ dy[i];
				
				if(ny < 0 || ny >= m) continue;
				if(map[nx][ny] == 0) continue;
				if(v[nx][ny]) continue;
				
				v[nx][ny] = true;
				q.offer(new int [] {nx, ny});
			}
			
			int start = Math.max(0, x - limit);
			int end = Math.min(n-1, x + limit);
			
			for (int i = start; i < end+1; i++) {
				if(i == x) continue;
				if(map[i][y] == 0) continue;
				if(v[i][y]) continue;
				
				v[i][y] = true;
				q.offer(new int [] {i,y});
			}
		}
		
		return false;
		
	}

}
