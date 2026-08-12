import java.util.Scanner;

class Solution
{
		public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for (int tc = 1; tc <= t; tc++) {
			int n = sc.nextInt();
			int[][] map = new int[n][n];
			
			for(int i = 0; i <n; i++) {
				String line = sc.next();
				for(int j = 0; j <n; j++) {
					map[i][j] = line.charAt(j) - '0';
				}
			}
			
			int num = n/2;
			int sum = 0;
			int a,b;
			
			for (int x = 0; x < num+1; x++) {
				a = num - x;
				b = num + x;
				for(int y = a; y < b+1; y++) {
					sum += map[x][y];
				}
			}
			for (int x = num-1; x > -1; x--) {
				a = num - x;
				b = num + x;
				for(int y = a; y < b+1; y++) {
					sum += map[n-x-1][n-y-1];
				}
			}
			System.out.println("#"+ tc + " " + sum);

		}
	}
}
