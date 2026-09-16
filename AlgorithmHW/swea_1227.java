import java.util.Scanner;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

class Solution
{
	static class Loc {
		int x, y;
		Loc(int x, int y){
			this.x = x;
			this.y = y;
		}
	}
	
	static int [] dx = {1, 0, -1, 0};
	static int [] dy = {0, 1, 0, -1};
	
	static char [][] map;
	static boolean [][] v;
	static int startX, startY, endX, endY;
	static boolean check;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = 10;
		for (int tc = 1; tc < T+1; tc++) {
			int tcase = sc.nextInt();
			
			map = new char [100][100];
			v = new boolean[100][100];
			
			for (int i = 0; i < 100; i++) {
				map[i] = sc.next().toCharArray();
			}
			
			for (int i = 0; i < 100; i++) {
				for (int j = 0; j < 100; j++) {
					if(map[i][j] == '2') {
						startX = i;
						startY = j;
					}
				}
			}
			
			check = false;
			v[startX][startY] = true;
			bfs(startX, startY);
			
			if(check) {
				System.out.println("#" + tc + " " + 1);
			}
			else {
				System.out.println("#" + tc + " " + 0);
			}

		}
	}
	
	private static void bfs(int x, int y) {
		Loc loc = new Loc(x, y);
		Queue<Loc> Q= new ArrayDeque<>();
		
		Q.offer(loc);
		
		while(!Q.isEmpty()) {
			Loc nQ = Q.poll();
			
			for (int i = 0; i < 4; i++) {
				int nx = nQ.x + dx[i];
				int ny = nQ.y + dy[i];
				
				if(nx >= 0 && nx < 100 && ny >= 0 && ny < 100
						&& !v[nx][ny] && map[nx][ny] != '1') {
					
					v[nx][ny] = true;
					loc = new Loc(nx, ny);
					Q.offer(loc);
					
					if(map[nx][ny] == '3') {
						check = true;
						return;
					}
				}
			}
		}
	}
}
