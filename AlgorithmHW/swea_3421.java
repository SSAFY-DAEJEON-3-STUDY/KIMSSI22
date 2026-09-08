import java.util.ArrayList;
import java.util.Scanner;

public class Solution {
	static int [] a, b;
	static int n, m, notIn;
	static boolean [] v1, v2;
	static ArrayList<Integer> ham;

	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		for(int test_case = 1; test_case <= T; test_case++)
		{
            n = sc.nextInt();
            m = sc.nextInt();
            int cnt = 1<<n;
            
            a = new int [m];
            b = new int [m];

            ham = new ArrayList<>();
            
            notIn = 0;
            
            if(m == 0) {
            	System.out.println("#" + test_case + " " + cnt);
            }
            else {
            	for (int i = 0; i < m; i++) {
      					a[i] = sc.nextInt();
      					b[i] = sc.nextInt();
      				}
            	
            	dfs(0);
            	
            	System.out.println("#" + test_case + " " + (cnt-notIn));
          }
		}
	}
	
	private static void dfs(int idx) {
		// 그 조합이 포함 되면 notIn++, 인덱스 다 돌아도 아웃
		if(idx == n) {
			for (int i = 0; i < m; i++) {
				if(ham.contains(a[i])&&ham.contains(b[i])) {
					notIn++;
					break;
				}
			}
			return;
		}
		
		//넣는다
		ham.add(idx+1);
		dfs(idx+1);
		ham.remove(ham.size()-1);

		//안 넣는다
		dfs(idx+1);	
	}
}
