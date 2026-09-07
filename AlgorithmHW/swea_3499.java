import java.util.ArrayList;
import java.util.Scanner;

class Solution
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		
		for(int tc = 1; tc <= t; tc++) {
			int n = sc.nextInt();
			ArrayList<String> card = new ArrayList<>();
			
			String [] cardA = new String [(n+1)/2];
			String [] cardB = new String [n/2];
			
			for (int i = 0; i < cardA.length; i++) {
				cardA[i] = sc.next();
			}
			for (int j = 0; j < cardB.length; j++) {
				cardB[j] = sc.next();
			}
			
			for (int k = 0; k < cardB.length; k++) {
				card.add(cardA[k]);
				card.add(cardB[k]);
			}
			
			if(cardA.length != cardB.length) {
				card.add(cardA[cardA.length-1]);
			}
			
			System.out.print("#"+tc+" ");
			for (String cardp : card) {
				System.out.print(cardp + " ");
			}
            System.out.println();
		}
	}
}
