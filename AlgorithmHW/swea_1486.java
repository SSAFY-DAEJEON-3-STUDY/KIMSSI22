import java.util.Scanner;

class Solution
{
	static int minTop;
	static int n, b;
	static int [] h;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		for(int tc = 1; tc< T+1; tc++) {
			n = sc.nextInt();
			b = sc.nextInt();
			h = new int [n];
			
			minTop = Integer.MAX_VALUE;
			
			for (int i = 0; i < n; i++) {
				h[i] = sc.nextInt();
			}
			dfs(0, 0);
			
			System.out.println("#" + tc +" "+(minTop - b));
		}
	}
	
	private static void dfs(int idx, int cnt_h) {
		if(cnt_h > minTop) {
			return;
		}
		if(idx == n) {
			if(cnt_h >= b && cnt_h < minTop) {
				minTop = cnt_h;
			}
			return;
		}
		
		//포함
		dfs(idx+1, cnt_h + h[idx]);
		
		//미포함
		dfs(idx+1, cnt_h);
	}
}
