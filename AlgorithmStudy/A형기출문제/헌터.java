package A형_기출문제;

import java.util.Scanner;

public class 헌터 {
	
	static int [] monsterx, humanx, monstery, humany;
	static int minPath, n;
	static int [][] map;
	static boolean [] vM, vH; 
	
	static int monsterNum;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		for (int tc = 1; tc < T+1; tc++) {
			n = sc.nextInt();
			map = new int [n][n];
			
			monsterx = new int [5];
			humanx = new int [5];
			monstery = new int [5];
			humany = new int [5];
			
			monsterNum = 0;
			for (int i = 0; i < n; i++) {
				for (int j = 0; j < n; j++) {
					map[i][j] = sc.nextInt();
					if(map[i][j] > 0) {
						monsterx[map[i][j]] = i;
						monstery[map[i][j]] = j;
						monsterNum++;
					}
					if(map[i][j] < 0) {
						humanx[(-1)*map[i][j]] = i;
						humany[(-1)*map[i][j]] = j;
					}
				}
			}
			
			vM = new boolean [5];
			vH = new boolean [5];
			minPath = Integer.MAX_VALUE;
			dfs(0, 0, 0, 0);

			System.out.println("#" + tc +" " + minPath);
		}

	}
	
	private static void dfs(int x, int y, int time, int cnt) {
		//현재 좌표, 누적 거리, 몬스터랑 인간 몇번 들렸는지
		if(time >= minPath) {
			return;
		}
		
		if(cnt == 2*monsterNum) {
			if(time < minPath) {
				minPath = time;
			}
			
			return;
		}
		
		//사람한테 가는 길
		for (int i = 1; i < monsterNum+1; i++) {
			if(!vH[i] && vM[i]) {
				vH[i] = true;
				int temp = Math.abs(x-humanx[i]) + Math.abs(y-humany[i]);
				
				dfs(humanx[i], humany[i], time+temp, cnt+1);
				
				vH[i] = false;
				
			}
		}
		
		//몬스터한테 가는 길 
		for (int i = 1; i < monsterNum+1; i++) {
			if(!vM[i]) {
				vM[i] = true;
				int temp = Math.abs(x-monsterx[i]) + Math.abs(y-monstery[i]);
				
				dfs(monsterx[i], monstery[i], time+temp, cnt+1);
				
				vM[i] = false;
				
			}
		}
	}
}
