import java.util.Scanner;

class Solution
{
	static int n, k, maxL, maxH;
	static int[] dr = {1,0,-1,0};
	static int[] dc = {0,1,0,-1};
	static int [][] map;
	static boolean [][] v;
	
	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		int T;
		T=sc.nextInt();

		for(int test_case = 1; test_case <= T; test_case++)
		{
			n = sc.nextInt();
			k = sc.nextInt();
			map = new int [n][n];
			v = new boolean[n][n];
			maxL = 0;
			maxH = 0;
			
			for (int i = 0; i < n; i++) {
				for (int j = 0; j < n; j++) {
					map[i][j] = sc.nextInt();
					
					if(map[i][j] > maxH) {
						maxH = map[i][j];
					}
				}
			}
			
			for (int i = 0; i < n; i++) {
				for (int j = 0; j < n; j++) {
					if(map[i][j]==maxH) {
						v[i][j] = true;
						dfs(i, j, false, 1);
						v[i][j] = false;
					}
				}
			}
			System.out.println("#"+test_case+" "+ maxL);
		}
	}
	
	private static void dfs(int r, int c, boolean useK, int cnt) {
		if(maxL < cnt) {
			maxL = cnt;
		}
		for (int i = 0; i < 4; i++) {
			int nr = r+dr[i];
			int nc = c+dc[i];
			
			if(0 <= nr && nr < n && 0 <= nc && nc < n && !v[nr][nc]) {
				if(map[r][c] > map[nr][nc]) {
					v[nr][nc] = true;
					dfs(nr, nc, useK, cnt+1);
					v[nr][nc] = false;
				}
				else if(!useK && map[nr][nc] - map[r][c] < k) {
					 int temp = map[nr][nc];
					 map[nr][nc] = map[r][c] -1;
					 v[nr][nc] = true;
					 dfs(nr, nc, true, cnt+1);
					 v[nr][nc] = false;
					 map[nr][nc] = temp;
				}
			}
		}
	}
}
