import java.util.Scanner;

class Solution
{
	static long [] X, Y;
	static int n;
	static boolean [] V;
	
	static double E, total;
	
	static long [] min;
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		for (int tc = 1; tc < T+1; tc++) {
			
			n = sc.nextInt();
			
			X = new long [n];
			Y = new long [n];
			min = new long [n];
			
			for (int i = 0; i < n; i++) {
				X[i] = sc.nextLong();
			}
			
			for (int i = 0; i < n; i++) {
				Y[i] = sc.nextLong();
			}
			
			for (int i = 0; i < n; i++) {
				min[i] = Long.MAX_VALUE;
			}
			
			E = sc.nextDouble();
			
			V = new boolean [n];
			
			total = 0;
			V[0] = true;
			min[0] = 0;
			prim(0);
			
			for (int i = 0; i < n; i++) {
				total += min[i];
			}
			
			System.out.println("#" + tc + " " + Math.round(total*E));
			
		}

	}
	
	private static void prim(int nNode) {
		
		for(int j = 0; j < n; j++) {
			for (int i = 0; i < n; i++) {
				if(i == nNode || V[i]) {
					continue;
				}
				
				long temp = (X[nNode]-X[i])*(X[nNode]-X[i]) + (Y[nNode]-Y[i])*(Y[nNode]-Y[i]);
				min[i] = Math.min(min[i], temp);
			}
			
			long minNode = Long.MAX_VALUE;
			int pNode = 0;
			
			for (int i = 0; i < n; i++) {
				if(i == nNode || V[i]) {
					continue;
				}
				
				if(minNode > min[i]) {
					minNode = min[i];
					
					pNode = i;
				}
	
			}
			
			V[pNode] = true;
			nNode = pNode;
		}

	}
}
