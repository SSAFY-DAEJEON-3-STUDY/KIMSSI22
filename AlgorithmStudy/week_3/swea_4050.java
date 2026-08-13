import java.util.Scanner;
import java.util.Arrays;

class Solution
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();

		for(int test_case = 1; test_case <= T; test_case++)
		{
			int n = sc.nextInt();
			int price = 0;
			int [] arr = new int [n];
			for(int i = 0; i < n ; i++) {
				arr[i] = sc.nextInt();
			}
			Arrays.sort(arr);
            
			for(int x = n-1; x > -1; x-=3) {
				price += arr[x];
				if(x-1 >= 0) {
					price += arr[x-1];
				}
			}
            
			System.out.println("#" + test_case + " " + price);
		}
	}
}
