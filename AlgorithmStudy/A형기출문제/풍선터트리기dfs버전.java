package A형_기출문제;

import java.util.ArrayList;
import java.util.Scanner;

public class 풍선터트리기 {
   static int n;
   static ArrayList<Integer> nums;
   static ArrayList<Integer> temp;
   static int maxNum;

   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      n = sc.nextInt();
      nums = new ArrayList<>();
      maxNum = 0;

      for (int i = 0; i < n; i++) {
         nums.add(sc.nextInt());
      }

      dfs(nums, 0);

      System.out.println(maxNum);
   }

   private static void dfs(ArrayList<Integer> nums, int cnt) {
      if(nums.isEmpty()) {
         if(maxNum < cnt) {
            maxNum = cnt;
         }
         return;
      }

      for (int i = 0; i < nums.size(); i++) {
    	  int a, b, c;
    	  
    	  if(i == 0) a = 1; else a = nums.get(i-1);
    	  if(i == nums.size() -1) c = 1; else c = nums.get(i+1);
    	  b = nums.get(i);
    	  
    	  temp = new ArrayList<>(nums);
    	  temp.remove(i);

    	  dfs(temp, cnt + (a*b*c));
      }
   }
}
