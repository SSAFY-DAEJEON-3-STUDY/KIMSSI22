import java.util.Scanner;
import java.io.FileInputStream;

class Solution
{
	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		for(int test_case = 1; test_case <= 10; test_case++)
		{
            int n = sc.nextInt();
            char [][] arr = new char[8][8];
            char [][] arr2 = new char[8][8];

            for (int i = 0; i < 8; i++) {
                String line = sc.next();
                for(int j = 0; j < 8; j++) {
                    arr[i][j] = line.charAt(j);
                    arr2[j][i] = line.charAt(j);
                }
            }

            int cnt = 0;
            int mid = n/2;

            for (int x = 0; x <8; x++) {
                for (int y = 0; y <8; y++) {

                    if(y+n == 9) {
                        break;
                    }

                    int cheak = 0;

                    for(int z = 0; z < mid; z++) {
                        if(arr[x][y+z] != arr[x][y+n-1-z]) {
                            cheak++;
                            break;
                        }				
                    }

                    for(int z = 0; z < mid; z++) {
                        if(arr2[x][y+z] != arr2[x][y+n-1-z]) {
                            cheak++;
                            break;
                        }					
                    }
                    cnt += 2;
                    cnt -= cheak;
                }
            }
            System.out.print("#" + test_case + " ");
            System.out.println(cnt);
		}
	}
}
