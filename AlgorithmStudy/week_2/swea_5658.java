import java.util.Collections;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

class Solution
{
	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		int T;
		T=sc.nextInt();

		for(int test_case = 1; test_case <= T; test_case++)
		{
			int n = sc.nextInt();
			int k = sc.nextInt();
			int num = n/4;
			int check = 0;
			
			char [] num_all = sc.next().toCharArray();
			Set<String> num_set = new TreeSet<>(Collections.reverseOrder());
			
			for (int i = 0; i < num; i++) {
				for (int l = 0; l< 4; l++) {
					char [] temp = new char[num];
				
					for(int j =0; j < num; j++) {
						temp[j] = num_all[check%n];
						check++;
					}
					String str = new String(temp);
					if (num_set.contains(str)) {
						continue;
					}
					else {
						num_set.add(str);
					}
				}
				check++;
			}
			
			String [] num_arr = num_set.toArray(new String[0]);
			int dec = Integer.parseInt(num_arr[k-1], 16);
			System.out.println("#"+test_case+" "+dec);
		}
	}
}
