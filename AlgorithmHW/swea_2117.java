import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class Solution {

	static int n, m;
	static int [][] map;
	static boolean [][] v;
	
	static int [] dx = {1, -1, 0, 0};
	static int [] dy = {0, 0, 1, -1};
	
	static int cntH, maxH;//집 수, 최대 집 수
	static int nk;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		for (int tc = 1; tc < T+1; tc++) {
			
			n = sc.nextInt();
			m = sc.nextInt();
			
			map = new int [n][n];
			
			for (int i = 0; i < n; i++) {
				for (int j = 0; j < n; j++) {
					map[i][j] = sc.nextInt();
				}
			}
			
			maxH = 0;
			for (int i = 0; i < n; i++) {
				for (int j = 0; j < n; j++) {
					bfs(i, j);
				}
			}
			
			System.out.println("#" + tc + " " + maxH);
			
		}
	}
	
	private static void bfs(int startX, int startY) {
		
		Queue<int []> q = new ArrayDeque<>();
		v = new boolean [n][n];
		
		int [] xy = {startX, startY};
		q.offer(xy);
		v[startX][startY] = true;

		cntH = 0;
		nk = 1;
		
		while(!q.isEmpty()) {
			int size = q.size();
			
			for (int i = 0; i < size; i++) {
				int [] nq = q.poll();
				
				if(map[nq[0]][nq[1]] == 1) {
					cntH++;
				}
				
				for (int j = 0; j < 4; j++) {
					int nx = nq[0] + dx[j];
					int ny = nq[1] + dy[j];
					
					if(nx >= 0 && nx < n && ny >= 0 && ny < n && !v[nx][ny]) {		
						int [] nxy = {nx, ny};
						q.offer(nxy);
						v[nx][ny] = true;
					}
				}
			}
			
			if((nk*nk + (nk-1)*(nk-1)) <= cntH*m) {
				if(maxH < cntH) {
					maxH = cntH;
				}
			}
			
			nk++;

		}

	}
}
