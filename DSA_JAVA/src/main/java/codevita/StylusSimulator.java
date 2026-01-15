package codevita;
import java.util.*;

public class StylusSimulator {
   static class Rect {
      int x, y, w, h;
      Rect(int x, int y, int w, int h) {
         this.x = x;
         this.y = y;
         this.w = w;
         this.h = h;
      }
      boolean same(int xx, int yy, int ww, int hh) {
         return x == xx && y == yy && w == ww && h == hh;
      }
   }

   static int M, N;
   static ArrayList<Rect> rects = new ArrayList<>();

   static boolean inBounds(int x, int y, int w, int h) {
      // grid is from (0,0) to (N-1, M-1) inclusive
      return x >= 0 && y >= 0 && x + w - 1 < N && y + h - 1 < M;
   }

   static boolean hasConflict(int x, int y, int w, int h, Rect ignore) {
      int l1 = x, r1 = x + w - 1, t1 = y, b1 = y + h - 1;
      for (Rect r : rects) {
         if (r == ignore) continue;
         int l2 = r.x, r2 = r.x + r.w - 1, t2 = r.y, b2 = r.y + r.h - 1;
         if (r1 < l2 - 1 || l1 > r2 + 1 || b1 < t2 - 1 || t1 > b2 + 1) continue;
         return true;
      }
      return false;
   }

   static Rect find(int x, int y, int w, int h) {
      for (Rect r : rects) {
         if (r.same(x, y, w, h)) return r;
      }
      return null;
   }

   static Rect findShrink(int x, int y, int w, int h) {
      for (Rect r : rects) {
         if (r.x == x && r.y == y && (r.w > w || r.h > h)) return r;
      }
      return null;
   }

   static Rect findExtend(int x, int y, int w, int h) {
      for (Rect r : rects) {
         if (r.x == x && r.y == y && (r.w < w || r.h < h)) return r;
      }
      return null;
   }

   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      M = sc.nextInt();
      N = sc.nextInt();
      int C = sc.nextInt();
      sc.nextLine();

      ArrayList<String> invalid = new ArrayList<>();
      for (int i = 0; i < C; i++) {
         String cmd = sc.nextLine();
         if (cmd.isEmpty()) { i--; continue; }
         String[] parts = cmd.trim().split("\\s+");
         String type = parts[0];
         int x = Integer.parseInt(parts[1]);
         int y = Integer.parseInt(parts[2]);
         int w = Integer.parseInt(parts[3]);
         int h = Integer.parseInt(parts[4]);
         boolean bad = false;

         if (type.equals("draw")) {
            if (!inBounds(x, y, w, h) || hasConflict(x, y, w, h, null)) bad = true;
            else rects.add(new Rect(x, y, w, h));
         } else if (type.equals("remove")) {
            Rect r = find(x, y, w, h);
            if (r == null) bad = true;
            else rects.remove(r);
         } else if (type.equals("shrink")) {
            Rect r = findShrink(x, y, w, h);
            if (r == null) bad = true;
            else {
               if (!inBounds(x, y, w, h) || hasConflict(x, y, w, h, r)) bad = true;
               else {
                  rects.remove(r);
                  rects.add(new Rect(x, y, w, h));
               }
            }
         } else if (type.equals("extend")) {
            Rect r = findExtend(x, y, w, h);
            if (r == null) bad = true;
            else {
               if (!inBounds(x, y, w, h) || hasConflict(x, y, w, h, r)) bad = true;
               else {
                  rects.remove(r);
                  rects.add(new Rect(x, y, w, h));
               }
            }
         }
         if (bad) invalid.add(cmd);
      }
      for (String s : invalid) System.out.println(s);
      System.out.println(rects.size());
   }
}