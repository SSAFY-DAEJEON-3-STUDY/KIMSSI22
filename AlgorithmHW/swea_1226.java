import java.util.Scanner;

class Solution
{
	static int [][] map;
	static int sx, sy;
	static int ex, ey;
	static int[] dx = {1,0,-1,0};
	static int[] dy = {0,1,0,-1};	
	static boolean possible;
	static boolean[][] v;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T=10;

		for(int test_case = 1; test_case <= T; test_case++)
		{
			int tc = sc.nextInt();
			possible = false;
			map = new int[16][16];
			v = new boolean[16][16];
			
			for (int i = 0; i < 16; i++) {
				String line = sc.next();
				for (int j = 0; j < 16; j++) {
					map[i][j] = line.charAt(j) - '0';
					if(map[i][j] == 2) {
						sx = i;
						sy = j;
					}
					if(map[i][j] == 3) {
						ex = i;
						ey = j;
					}
				}
			}
			
			dfs(sx,sy);
			
			System.out.print("#"+tc+" ");
			if(!possible) {
				System.out.println(0);
			}else {
				System.out.println(1);
			}
		
		}

	}
	
	private static void dfs (int x, int y) {
		if(x == ex && y == ey) {
			possible = true;
			return;
		}
		
		v[x][y] = true;
		
		for (int i = 0; i<4; i++) {
			int nx = x + dx[i];
			int ny = y + dy[i];
			
			if(nx > 0 && nx <16 && ny > 0 && ny <16) {
				if(!v[nx][ny] && map[nx][ny] != 1) {
					dfs(nx, ny);
				}
			}
		}	
	}
}
