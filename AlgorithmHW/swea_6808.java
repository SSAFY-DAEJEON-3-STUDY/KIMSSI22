import java.util.ArrayList;
import java.util.Scanner;

class Solution
{
	static ArrayList<Integer> Gcard;
	static ArrayList<Integer> Icard;
	static boolean [] v;
	static int win;
	static int lose;

	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		int T;
		T=sc.nextInt();

		for(int test_case = 1; test_case <= T; test_case++)
		{
			Icard = new ArrayList<>();
			Gcard = new ArrayList<>();
			v = new boolean[9];
			win = 0;
			lose = 0;
			
			for (int i = 0; i < 9; i++) {
				Gcard.add(sc.nextInt());
			}
			
			for(int i = 1; i <= 18; i++) {
				if(!Gcard.contains(i)) {
					Icard.add(i);
				}
			}
			
			dfs(0, 0, 0);
			
			System.out.println("#"+test_case+" "+win+" "+lose);

		}
	}
	
	private static void dfs(int idx, int Gscore, int Iscore) {
		if(idx >= 9) {
			if(Gscore > Iscore) {
				win++;
			}
			else if(Gscore < Iscore) {
				lose++;
			}
			return;
		}
		
		int nG = Gcard.get(idx);
		
		for (int i = 0; i < 9; i++) {
			if(!v[i]) {
				v[i] = true;
				int nI = Icard.get(i);
				if(nG > nI) {
					Gscore += nG + nI;
				}
				else if(nG < nI){
					Iscore += nG + nI;
				}
			}
			else {
				continue;
			}
			
			dfs(idx+1, Gscore, Iscore);

			v[i] = false;
			int nI = Icard.get(i);
			if(nG > nI) {
				Gscore -= nG + nI;
			}
			else if(nG < nI){
				Iscore -= nG + nI;
			}
		}
	} 
}
