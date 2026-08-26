import java.util.ArrayList;
import java.util.Scanner;

class Solution
{
	static int n, maxCnt, minLine;
	static int[] dr = {1,0,-1,0};
	static int[] dc = {0,1,0,-1};
	static int [][] map;
	static boolean [][] v;
	static ArrayList<Integer> xList;
	static ArrayList<Integer> yList;

	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		int T;
		T=sc.nextInt();
		
		for(int test_case = 1; test_case <= T; test_case++)
		{
			n = sc.nextInt();
			map = new int [n][n];
			v = new boolean[n][n];
			maxCnt = 0;
			minLine = 0;
			xList = new ArrayList<>();
			yList = new ArrayList<>();
			
			for (int i = 0; i < n; i++) {
				for (int j = 0; j < n; j++) {
					map[i][j] = sc.nextInt();
					if(map[i][j] == 1) {
						v[i][j] = true;
						if(i>0 && i<n-1 && j>0 && j<n-1) {
							xList.add(i);
							yList.add(j);
						}							
					}
				}
			}
			
			dfs(0, 0, 0);

			System.out.println("#"+ test_case + " " + minLine);
			
		}
	}
	
	private static void dfs(int cnt, int line, int xyCnt){
		
		if(maxCnt < cnt) {
			maxCnt = cnt;
			minLine = line;
		}
		else if (maxCnt == cnt && minLine > line) {
			minLine = line;
		}
		
		if(xyCnt == xList.size()) {
			return;
		}
		
		for (int i = 0; i < 4; i++) {
			int nr = xList.get(xyCnt) + dr[i];
			int nc = yList.get(xyCnt) + dc[i];
			int check = 0;
			while (nr>=0 && nr<n && nc>=0 && nc<n) {
				if(v[nr][nc]==true) {
					check = 1;
					break;
				}
				nr += dr[i];
				nc += dc[i];	
			}
			
			if(check == 0) {
				nr = xList.get(xyCnt) + dr[i];
				nc = yList.get(xyCnt) + dc[i];
				while (nr>=0 && nr<n && nc>=0 && nc<n) {
					v[nr][nc] = true;
					line++;
					nr += dr[i];
					nc += dc[i];
				}
				
				dfs(cnt+1, line, xyCnt+1);
				
				nr = xList.get(xyCnt) + dr[i];
				nc = yList.get(xyCnt) + dc[i];
				while (nr>=0 && nr<n && nc>=0 && nc<n) {
					v[nr][nc] = false;
					line--;
					nr += dr[i];
					nc += dc[i];
				}
			}
		}
		
		dfs(cnt, line, xyCnt+1);

	}    
}
