

import java.util.*;

public class TwoScouts {
   static int N, M;
   static ArrayList<Integer>[] graph;
   static int min = Integer.MAX_VALUE;
   static int start1, start2, outpost;

   // Find all simple paths from src to dest, store them as list of sets
   static void dfs(int curr, int dest, boolean[] visited, ArrayList<Integer> path, ArrayList<ArrayList<Integer>> allPaths) {
      if (curr == dest) {
         allPaths.add(new ArrayList<>(path));
         return;
      }
      for (int next : graph[curr]) {
         if (!visited[next]) {
            visited[next] = true;
            path.add(next);
            dfs(next, dest, visited, path, allPaths);
            path.remove(path.size() - 1);
            visited[next] = false;
         }
      }
   }

   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      N = sc.nextInt();
      M = sc.nextInt();
      graph = new ArrayList[N + 1];
      for (int i = 1; i <= N; i++) graph[i] = new ArrayList<>();
      for (int i = 0; i < M; i++) {
         int a = sc.nextInt(), b = sc.nextInt();
         graph[a].add(b);
         graph[b].add(a);
      }
      start1 = sc.nextInt();
      start2 = sc.nextInt();
      outpost = sc.nextInt();

      ArrayList<ArrayList<Integer>> paths1 = new ArrayList<>();
      ArrayList<ArrayList<Integer>> paths2 = new ArrayList<>();

      // Paths for scout 1
      boolean[] visited1 = new boolean[N + 1];
      visited1[start1] = true;
      ArrayList<Integer> path1 = new ArrayList<>();
      path1.add(start1);
      dfs(start1, outpost, visited1, path1, paths1);

      // Paths for scout 2
      boolean[] visited2 = new boolean[N + 1];
      visited2[start2] = true;
      ArrayList<Integer> path2 = new ArrayList<>();
      path2.add(start2);
      dfs(start2, outpost, visited2, path2, paths2);

      // Try all path pairs, check for overlap except at outpost
      for (ArrayList<Integer> p1 : paths1) {
         HashSet<Integer> set1 = new HashSet<>(p1);
         set1.remove(outpost);
         for (ArrayList<Integer> p2 : paths2) {
            HashSet<Integer> set2 = new HashSet<>(p2);
            set2.remove(outpost);
            boolean ok = true;
            for (int v : set1) {
               if (set2.contains(v)) {
                  ok = false;
                  break;
               }
            }
            if (ok) {
               HashSet<Integer> all = new HashSet<>(p1);
               all.addAll(p2);
               int cnt = all.size();
               if (cnt < min) min = cnt;
            }
         }
      }
      if (min == Integer.MAX_VALUE)
         System.out.println("Impossible");
      else
         System.out.println(min);
   }
}