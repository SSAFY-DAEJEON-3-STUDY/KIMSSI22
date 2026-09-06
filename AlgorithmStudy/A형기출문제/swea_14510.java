package study;

import java.util.Scanner;

public class swea14510 {

	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		int T;
		T=sc.nextInt();

		for(int test_case = 1; test_case <= T; test_case++)
		{
			int n = sc.nextInt();
			
			int tree[] = new int [n];
			int maxTree = 0;
			int oneday = 0;
			int twoday = 0;
			
			for (int i = 0; i < n; i++) {
				tree[i] = sc.nextInt();
				if(tree[i] > maxTree) {
					maxTree = tree[i];
				}
			}
			
			for (int i = 0; i < n; i++) {
				//홀수 날이 필요한 날 수
				oneday += (maxTree - tree[i]) % 2;
				//짝수 날이 필요한 날 수
				twoday += (maxTree - tree[i]) / 2;
			}
			
			while(twoday > oneday+1) {
				twoday--; //짝수 날이 많아서 하루 줄이면
				oneday += 2; //홀수 날은 두번 늘림		
			}
			
			if(twoday < oneday) {
				System.out.println("#"+ test_case + " " + (oneday*2 - 1));
			}
			else {
				System.out.println("#"+ test_case + " " + twoday*2);
			}
		}
	}
}
