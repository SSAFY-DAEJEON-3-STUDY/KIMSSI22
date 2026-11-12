package algostudy;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.Scanner;

public class 수강신청 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		for (int tc = 1; tc < T+1; tc++) {
			int n = sc.nextInt();
			
			ArrayList<Integer> [] graph = new ArrayList [n+1];
			
			
			for (int i = 1; i < n+1; i++) {
				int preCnt = sc.nextInt();
				ArrayList<Integer> temp = new ArrayList<>();
				for (int j = 0; j < preCnt; j++) {
					temp.add(sc.nextInt());
				}
				
				graph[i] = new ArrayList<>(temp);
			} 
			
			Queue<Integer> q = new ArrayDeque<>();
			int termCnt = 0;
			int checkCnt = 0;
			boolean [] v = new boolean [n+1];
			
			for (int i = 1; i < n+1; i++) {
				if(graph[i].size() == 0) {
					q.offer(i);
					v[i] = true;
				}
			}
			
			//termCnt += 1;
			checkCnt = q.size();
			
			while(!q.isEmpty()) {
				int delClass = q.poll();
				
				for (int i = 1; i < n+1; i++) {
					if(graph[i].contains(delClass)) {
						graph[i].remove(Integer.valueOf(delClass));
					}
				}
				
				for (int i = 1; i < n+1; i++) {
					if(graph[i].size() == 0 && !v[i]) {
						q.offer(i);
						v[i] = true;
					}
				}
				
				checkCnt--;
				if(checkCnt == 0) {
					termCnt += 1;
					checkCnt = q.size();
				}
			}
			
			boolean check = true;
			for (int i = 1; i < n+1; i++) {
				if(graph[i].size() != 0) {
					check = false;
				}
			}
			
			if(check) {
				System.out.println("#" + tc + " " + termCnt);
			}
			else {
				System.out.println("#" + tc + " " + (-1));
			}
		}
	}
}



//제안 받은 코드
/*

package algostudy;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.Scanner;

public class 수강신청 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        for (int tc = 1; tc <= T; tc++) {

            int n = sc.nextInt();

            ArrayList<Integer>[] graph = new ArrayList[n + 1];

            for (int i = 1; i <= n; i++) {

                int preCnt = sc.nextInt();

                graph[i] = new ArrayList<>();

                for (int j = 0; j < preCnt; j++) {
                    graph[i].add(sc.nextInt());
                }
            }

            Queue<Integer> q = new ArrayDeque<>();

            int termCnt = 0;
            int checkCnt = 0;

            boolean[] v = new boolean[n + 1];

            // 선수 과목이 없는 과목부터 시작
            for (int i = 1; i <= n; i++) {

                if (graph[i].size() == 0) {
                    q.offer(i);
                    v[i] = true;
                }
            }

            int count = 0;

            while (!q.isEmpty()) {

                int size = q.size();
                termCnt++;

                for (int k = 0; k < size; k++) {

                    int delClass = q.poll();
                    count++;

                    // 선수 과목 제거
                    for (int i = 1; i <= n; i++) {

                        if (graph[i].contains(delClass)) {
                            graph[i].remove(Integer.valueOf(delClass));
                        }
                    }

                    // 새롭게 수강 가능한 과목 추가
                    for (int i = 1; i <= n; i++) {

                        if (graph[i].size() == 0 && !v[i]) {
                            q.offer(i);
                            v[i] = true;
                        }
                    }
                }
            }

            // 사이클 검사
            if (count == n) {
                System.out.println("#" + tc + " " + termCnt);
            } else {
                System.out.println("#" + tc + " " + (-1));
            }
        }
    }
}

 */
