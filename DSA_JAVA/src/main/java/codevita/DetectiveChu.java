package codevita;

import java.util.*;

public class DetectiveChu {
   static int[] dx = {-1, 0, 1, 0}; // up, right, down, left
   static int[] dy = {0, 1, 0, -1};
   static int R, C;
   static char[][] grid;
   static String seq;

   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      R = sc.nextInt();
      C = sc.nextInt();
      grid = new char[R][C];
      for (int i = 0; i < R; i++) {
         String line = sc.next();
         grid[i] = line.toCharArray();
      }
      seq = sc.next();

      // Store all possible final positions
      boolean[][] possible = new boolean[R][C];

      for (int x = 0; x < R; x++) {
         for (int y = 0; y < C; y++) {
            if (grid[x][y] == '.') {
               for (int dir = 0; dir < 4; dir++) {
                  int cx = x, cy = y, cd = dir;
                  boolean valid = true;
                  for (char move : seq.toCharArray()) {
                     if (move == 'L') {
                        cd = (cd + 3) % 4;
                     } else if (move == 'R') {
                        cd = (cd + 1) % 4;
                     } else if (move == 'S') {
                        int nx = cx + dx[cd];
                        int ny = cy + dy[cd];
                        if (nx < 0 || nx >= R || ny < 0 || ny >= C || grid[nx][ny] == '#') {
                           valid = false;
                           break;
                        }
                        cx = nx;
                        cy = ny;
                     }
                  }
                  if (valid) possible[cx][cy] = true;
               }
            }
         }
      }

      int count = 0;
      for (int i = 0; i < R; i++)
         for (int j = 0; j < C; j++)
            if (possible[i][j]) count++;

      if (count == 0)
         System.out.println("Impossible");
      else
         System.out.println(count);
   }
}
