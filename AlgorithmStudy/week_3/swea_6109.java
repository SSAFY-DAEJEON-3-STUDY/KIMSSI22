import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

class Solution
{
	public static void main(String args[]) throws Exception
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(br.readLine());

		for(int test_case = 1; test_case <= T; test_case++)
		{
			StringTokenizer st = new StringTokenizer(br.readLine());
			int n = Integer.parseInt(st.nextToken());
			String navi = st.nextToken();
			
			int [][] arr = new int [n][n];
			
			for (int i = 0; i < n; i++) {
				st = new StringTokenizer(br.readLine());
				for (int j = 0; j < n; j++) {
					arr[i][j] = Integer.parseInt(st.nextToken());
				}
			}
			System.out.println("#"+test_case);
			switch (navi) {
			case "right":
				moveRight(arr,n);
				break;
				
			case "left":
				moveLeft(arr,n);
				break;
				
			case "up":
				moveUp(arr,n);
				break;
				
			case "down":
				moveDown(arr,n);
				break;		
				
			default:
				break;
			}
		}
	}
	
	private static void moveRight(int[][] arr, int n) {
		int [][] arr2 = new int[n][n];
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				arr2[i][j] = 0;
			}
		}
		for (int i = 0; i < n; i++) {
			ArrayList<Integer> list = new ArrayList<>();
			
			for (int j = 0; j < n; j++) {
				if(arr[i][j] != 0) {
					list.add(arr[i][j]);
				}
			}
			for (int x = list.size()-1; x > 0; x--) {
				if(list.get(x).equals(list.get(x-1))) {
					list.set(x, 2*list.get(x));
					list.remove(x-1);
					x--;
				}
			}
			for (int y = 0; y < list.size(); y++) {
				arr2[i][n-y-1] = list.get(list.size()-y-1);
			}
			for (int z = 0; z < n; z++) {
				System.out.print(arr2[i][z]+ " ");
			}
			System.out.println();
		}
	}
	
	private static void moveLeft(int[][] arr, int n) {
		int [][] arr2 = new int[n][n];
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				arr2[i][j] = 0;
			}
		}
		for (int i = 0; i < n; i++) {
			ArrayList<Integer> list = new ArrayList<>();
			
			for (int j = 0; j < n; j++) {
				if(arr[i][j] != 0) {
					list.add(arr[i][j]);
				}
			}
			for (int x = 0; x < list.size()-1; x++) {
				if(list.get(x).equals(list.get(x+1))) {
					list.set(x, 2*list.get(x));
					list.remove(x+1);
				}
			}
			for (int y = 0; y < list.size(); y++) {
				arr2[i][y] = list.get(y);
			}
			for (int z = 0; z < n; z++) {
				System.out.print(arr2[i][z]+ " ");
			}
			System.out.println();
		}
	}
	
	private static void moveUp(int[][] arr, int n) {
		int [][] arr2 = new int[n][n];
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				arr2[i][j] = 0;
			}
		}
		for (int i = 0; i < n; i++) {
			ArrayList<Integer> list = new ArrayList<>();
			
			for (int j = 0; j < n; j++) {
				if(arr[j][i] != 0) {
					list.add(arr[j][i]);
				}
			}
			for (int x = 0; x < list.size()-1; x++) {
				if(list.get(x).equals(list.get(x+1))) {
					list.set(x, 2*list.get(x));
					list.remove(x+1);
				}
			}
			for (int y = 0; y < list.size(); y++) {
				arr2[y][i] = list.get(y);
			}
		}
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				System.out.print(arr2[i][j]+ " ");
			}
			System.out.println();
		}	
	}
	
	private static void moveDown(int[][] arr, int n) {
		int [][] arr2 = new int[n][n];
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				arr2[i][j] = 0;
			}
		}
		for (int i = 0; i < n; i++) {
			ArrayList<Integer> list = new ArrayList<>();
			
			for (int j = 0; j < n; j++) {
				if(arr[j][i] != 0) {
					list.add(arr[j][i]);
				}
			}
			for (int x = list.size()-1; x > 0; x--) {
				if(list.get(x).equals(list.get(x-1))) {
					list.set(x, 2*list.get(x));
					list.remove(x-1);
					x--;
				}
			}
			for (int y = 0; y < list.size(); y++) {
				arr2[n-y-1][i] = list.get(list.size()-y-1);
			}
		}
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				System.out.print(arr2[i][j]+ " ");
			}
			System.out.println();
		}
	}
}
