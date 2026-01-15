package codevita;
import java.util.*;

public class HomeToHome {
   static Map<String, Integer> nodeId = new HashMap<>();
   static List<List<Integer>> graph = new ArrayList<>();
   static int nodeCount = 0;
   static int home;
   static Set<String> uniqueCycles = new HashSet<>();

   static int getNode(int x, int y) {
      String key = x + "," + y;
      if (!nodeId.containsKey(key)) {
         nodeId.put(key, nodeCount);
         graph.add(new ArrayList<>());
         return nodeCount++;
      }
      return nodeId.get(key);
   }

   // Canonicalize a cycle: smallest rotation of either direction
   static String canonical(List<Integer> path) {
      int n = path.size();
      String[] arr = new String[n];
      for (int i = 0; i < n; i++) arr[i] = path.get(i).toString();
      String min = null;
      // Forward
      for (int i = 0; i < n; i++) {
         StringBuilder sb = new StringBuilder();
         for (int j = 0; j < n; j++) sb.append(arr[(i + j) % n]).append(";");
         String s = sb.toString();
         if (min == null || s.compareTo(min) < 0) min = s;
      }
      // Reverse
      for (int i = 0; i < n; i++) {
         StringBuilder sb = new StringBuilder();
         for (int j = 0; j < n; j++) sb.append(arr[(i - j + n) % n]).append(";");
         String s = sb.toString();
         if (min == null || s.compareTo(min) < 0) min = s;
      }
      return min;
   }

   static void dfs(int curr, int prev, boolean[] visited, List<Integer> path, int depth) {
      visited[curr] = true;
      path.add(curr);
      for (int next : graph.get(curr)) {
         if (next == home && depth >= 3) { // At least 3 nodes (including home twice)
            List<Integer> cycle = new ArrayList<>(path);
            uniqueCycles.add(canonical(cycle));
         } else if (!visited[next]) {
            dfs(next, curr, visited, path, depth + 1);
         }
      }
      visited[curr] = false;
      path.remove(path.size() - 1);
   }

   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int N = sc.nextInt();
      for (int i = 0; i < N; i++) {
         int x1 = sc.nextInt(), y1 = sc.nextInt(), x2 = sc.nextInt(), y2 = sc.nextInt();
         int u = getNode(x1, y1);
         int v = getNode(x2, y2);
         graph.get(u).add(v);
         graph.get(v).add(u);
      }
      int hx = sc.nextInt(), hy = sc.nextInt();
      home = getNode(hx, hy);

      boolean[] visited = new boolean[nodeCount];
      List<Integer> path = new ArrayList<>();
      dfs(home, -1, visited, path, 1);

      System.out.println(uniqueCycles.size());
   }
}