import java.util.Scanner;

class Solution
{
	static int n, l, maxScore;
	static int [] t, k;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int Tc = sc.nextInt();
		for (int tc = 1; tc <= Tc; tc++) {
			n = sc.nextInt();
			l = sc.nextInt();
			
			t = new int [n];
			k = new int [n];
			
			for (int i = 0; i < n; i++) {
				t[i] = sc.nextInt();
				k[i] = sc.nextInt();
			}

			maxScore = 0;

			dfs(0, 0, 0);
			
			System.out.println("#"+tc+" "+maxScore);
		} 
	}
	
	//몇번 재료까지 봤는지, 누적 점수, 누적 칼로리
	private static void dfs(int cnt, int score, int cal) {
		if(cnt >= n) {
			if(cal <= l && score > maxScore) {
				maxScore = score;
			}
			return;
		}
		
		//재료 선택
		dfs(cnt + 1, score + t[cnt], cal + k[cnt]);
		
		//재료 선택 안함
		dfs(cnt + 1, score, cal);

	}
}
