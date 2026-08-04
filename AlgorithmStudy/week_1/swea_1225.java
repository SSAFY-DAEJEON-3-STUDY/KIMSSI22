import java.util.Scanner;

class Solution
{
	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		int T = 10;
		
		for(int test_case = 1; test_case <= T; test_case++)
		{
            int TC = sc.nextInt();
            int [] arr = new int[8];
            for (int i =0; i < 8; i++){
                arr[i] = sc.nextInt();
            }

            int idx = 0;
            int check = 0;

            while(true){

                for (int j = 1; j < 6; j++){
                    arr[idx % 8] -= j;
                    if(arr[idx % 8] <= 0){
                        check++;
                        arr[idx % 8] = 0;
                        break;
                    }
                    idx++;
                }
                if (check != 0){
                    idx++;
                    break;
                }
            }

            System.out.print("#"+TC);
            for (int x = 0; x < 8; x++){
                System.out.print(" "+arr[(idx+x)%8]);
            }
            System.out.println();
			
		}
	}
}
