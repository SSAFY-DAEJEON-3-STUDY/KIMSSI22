import java.util.Scanner;

class Solution
{
	static int minCnt, d, w, k;
	static int [][] arr, arrtemp;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		for (int tc = 1; tc < T+1; tc++) {
			
			d = sc.nextInt();
			w = sc.nextInt();
			k = sc.nextInt();
			
			arr = new int [d][w];
			arrtemp = new int [d][w];
			
			for (int i = 0; i < d; i++) {
				for (int j = 0; j < w; j++) {
					arr[i][j] = sc.nextInt();
					arrtemp[i][j] = arr[i][j];
				}
			}
			
			minCnt = Integer.MAX_VALUE;
			dfs(0, 0);
			
			System.out.println("#" + tc + " " + minCnt);
			
		}

	}
	
	private static void dfs(int cnt, int Didx) {//물약 사용 횟수, 지금 몇줄 까지 햇는지
		boolean check = false;
		for (int i = 0; i < w; i++) {
			int count = 1;
			check = false;
			for (int j = 1; j < d; j++) {
				if(arrtemp[j][i] == arrtemp[j-1][i]) {
					count++;
				}
				else {
					count = 1;
				}
				
				if(count == k) {
					check = true;
					break;
				}
			}
			
			if(!check) {
				break;
			}
		}
		
		if(check) {
			if(cnt < minCnt) {
				minCnt = cnt;
			}
			return;
		}
		
		if(Didx == d) {
			return;
		}

		
		// A 투여
		for (int j = 0; j < w; j++) {
			arrtemp[Didx][j] = 0;
		}
		dfs(cnt+1, Didx+1);
		for (int j = 0; j < w; j++) {
			arrtemp[Didx][j] = arr[Didx][j];
		}
		
		// B 투여
		for (int j = 0; j < w; j++) {
			arrtemp[Didx][j] = 1;
		}
		dfs(cnt+1, Didx+1);
		for (int j = 0; j < w; j++) {
			arrtemp[Didx][j] = arr[Didx][j];
		}
		
		// 투여 안함
		dfs(cnt, Didx+1);
	}
}
