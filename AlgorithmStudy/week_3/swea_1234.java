import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Solution
{
	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		int T = 10;
		
		for(int test_case = 1; test_case <= T; test_case++) {
			int n = sc.nextInt();
			
			String line = sc.next();
			List<Integer> list = new ArrayList<>();
			for (int i =0; i < n; i++) {
				list.add(line.charAt(i)-'0');
			}
			
			while(true) {
				int cnt = 0;
				for(int j = 0; j < list.size()-1; j++) {
					if(list.get(j).equals(list.get(j+1))) {
						list.remove(j);
						list.remove(j);
						cnt++;
					}
				}
				if(cnt == 0) {
					break;
				}
			}
			System.out.print("#"+ test_case +" ");
			for(int num : list) {
				System.out.print(num);
			}
            System.out.println();
		}
	}
}
