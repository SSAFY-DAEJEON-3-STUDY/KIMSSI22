package study;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class 수강신청 {
/*
 * 일단 map을 2개 만들어서 하나는 내가 선수 과목인 것, 나한테 필요한 선수과목 총 2개를 관리함
 * mapB에서 사이즈 0인걸 찾아서 삭제하고 mapA에서 삭제한거가 관여한 과목을 확인하고 mapB에서 그 과목을 뺌
 * 그리고 다시 size 0인걸 찾아서 삭제... 
 * mapB가 empty 일때까지 반복해야하는데 사이즈 0인 과목도 없고 mapB가 empty도 아니면 -1 출력
 */

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int T = sc.nextInt();
		
		for (int tc = 1; tc < T+1; tc++) {
			int n = sc.nextInt();
			
			int cnt = 0; // 학기
			
			Map<Integer, List<Integer>> mapA = new HashMap<>();
			Map<Integer, List<Integer>> mapB = new HashMap<>();
			
			for (int i = 1; i < n+1; i++) {
				mapB.put(i, new ArrayList<>());
			}
			
			for (int i = 1; i < n+1; i++) {
				int subjectNum = sc.nextInt();

				for (int j = 0; j < subjectNum; j++) {
					int subject = sc.nextInt();
					
					mapA.computeIfAbsent(subject, k -> new ArrayList<>()).add(i);
					mapB.get(i).add(subject);;
					
				}
			}
			
			while(!mapB.isEmpty()) {
				
				List<Integer> emptyKeys = new ArrayList<>();
				
				for (int i = 1; i < n+1; i++) {
					
					if(mapB.containsKey(i) && mapB.get(i).isEmpty()) {
						emptyKeys.add(i);
						mapB.remove(i);
					}
				}
				
				if(emptyKeys.isEmpty()) {
					cnt = -1;
					break;
				}
				
				for (int completeSub : emptyKeys) {
					if(mapA.containsKey(completeSub)) {
						for (int nextSub : mapA.get(completeSub)) {
							if(mapB.containsKey(nextSub)) {
								mapB.get(nextSub).remove(Integer.valueOf(completeSub));
							}
						}
					}
				}
				
				cnt++;
			}
			
			System.out.println("#" + tc + " " + cnt);
		}
	}
}
