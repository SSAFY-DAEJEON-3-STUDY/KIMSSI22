import java.util.Scanner;

class Solution {
    public static void main(String args[]) throws Exception {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        for (int test_case = 1; test_case <= T; test_case++) {
            int n = sc.nextInt();

            int[] tree = new int[n];
            int maxTree = 0;

            for (int i = 0; i < n; i++) {
                tree[i] = sc.nextInt();
                maxTree = Math.max(maxTree, tree[i]);
            }

            int answer = Integer.MAX_VALUE;

            // 목표 높이를 maxTree 또는 maxTree + 1로 설정
            for (int target = maxTree; target <= maxTree + 1; target++) {

                int oneday = 0;
                int twoday = 0;

                for (int i = 0; i < n; i++) {
                    int diff = target - tree[i];

                    oneday += diff % 2;
                    twoday += diff / 2;
                }

                // +2 작업을 +1 작업 두 번으로 변환
                while (twoday > oneday + 1) {
                    twoday--;
                    oneday += 2;
                }

                int days = Math.max(oneday * 2 - 1, twoday * 2);

                answer = Math.min(answer, days);
            }

            System.out.println("#" + test_case + " " + answer);
        }
    }
}

/*
Input : 1 1 1 1 1 2
Output : 8
*/
