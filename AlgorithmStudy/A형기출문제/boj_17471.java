package algostudy;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class 게리맨더링 {
	
	static int n;
	static int [] population;
	static ArrayList<int []> zoneData;
	static int [] zonDataNum;
	
	static ArrayList<Integer> A, B;
	
	static int minGap;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		n = sc.nextInt();
		
		population = new int [n];
		zonDataNum = new int [n];
		
		for (int i = 0; i < n; i++) {
			population[i] = sc.nextInt();
		}
		
		zoneData = new ArrayList<>();
		
		for (int i = 0; i < n; i++) {
			int num = sc.nextInt();
			zonDataNum[i] = num;
			int [] temp = new int [num];
			for (int j = 0; j < num; j++) {
				temp[j] = sc.nextInt();
			}
			zoneData.add(temp);
		}
		
		A = new ArrayList<>();
		B = new ArrayList<>();
		
		minGap = -1;
		dfs(0);
		
		System.out.println(minGap);

	}
	
	private static void dfs(int idx) {
		if(idx == n) {
			if(checkconnect(A, B) == true/*만약 checkconnect이 true면*/) {
				int temp = 0;
				int Asum = 0;
				int Bsum = 0;
				
				for (Integer i : A) {
					Asum+= population[i];
				}
				
				for (Integer i : B) {
					Bsum+= population[i];
				}
				// Math.abs(A합 - B합)
				temp = Math.abs(Asum-Bsum);
				if(minGap == -1) {
					//그냥 무조건 넣고
					minGap = temp;
				}
				else {
					minGap = Math.min(minGap, temp);
				}
			}
			return;
		}
		
		//A에 들어가기
		A.add(idx);
		dfs(idx+1);
		A.remove(A.size()-1);
		
		//B에 들어가기
		B.add(idx);
		dfs(idx+1);
		B.remove(B.size()-1);
		
	}
	
	private static boolean checkconnect(ArrayList<Integer> A, ArrayList<Integer> B) {
		if(A.size() == 0 || B.size() == 0) {
			return false;
		}
		
		if(!bfs(A, true)) return false;
		if(!bfs(B, false)) return false;
		
		return true;
		
	
	}
	
	private static boolean bfs(ArrayList<Integer> group, boolean isA) {
		boolean [] v = new boolean [n];
		
		Queue<Integer> q = new LinkedList<>();
		
		int start = group.get(0);
		q.offer(start);
		v[start] = true;
		
		int count = 1;

		while(!q.isEmpty()) {
			int current = q.poll();
			int [] nodemap = zoneData.get(current);
			
			for (int next : nodemap) {
				int nextidx = next-1;
				
				if(!v[nextidx]) {
					if(isA && A.contains(nextidx)) {
						v[nextidx] = true;
						q.offer(nextidx);
						count++;
					}
					else if(!isA && B.contains(nextidx)) {
						v[nextidx] = true;
						q.offer(nextidx);
						count++;
					}
				}
			}
		}
		
		return count == group.size();
	}

}
