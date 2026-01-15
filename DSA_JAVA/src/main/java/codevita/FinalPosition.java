package codevita;
import java.util.*;

public class FinalPosition {
   static class Slider {
      int x1, y1, x2, y2;
      Slider(int a, int b, int c, int d) { x1 = a; y1 = b; x2 = c; y2 = d; }
      // Checks if vertical drop at (sx,sy) lands on this slider (including endpoints)
      Integer hit(int sx, int sy) {
         int minX = Math.min(x1, x2), maxX = Math.max(x1, x2);
         if (sx < minX || sx > maxX) return null;
         if (Math.abs(x2 - x1) != Math.abs(y2 - y1)) return null; // only 45°
         int dx = x2 - x1, dy = y2 - y1;
         // Lands at endpoint?
         if (sx == x1) {
            if (y1 < sy && y1 > 0) return y1;
         }
         if (sx == x2) {
            if (y2 < sy && y2 > 0) return y2;
         }
         // Lands on slider between endpoints?
         if (dx != 0 && sx != x1 && sx != x2) {
            int distX = sx - x1;
            if (distX * dx < 0) return null; // wrong direction
            if (distX % dx != 0) return null;
            int y = y1 + dy * distX / dx;
            // check strictly between endpoints
            int minY = Math.min(y1, y2), maxY = Math.max(y1, y2);
            if (y < sy && y > minY && y < maxY && y > 0) return y;
         }
         return null;
      }
      // Return slider endpoint opposite to (x, y)
      int[] otherEnd(int x, int y) {
         if (x == x1 && y == y1) return new int[]{x2, y2};
         return new int[]{x1, y1};
      }
   }

   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      ArrayList<Slider> sliders = new ArrayList<>();
      for (int i = 0; i < n; i++)
         sliders.add(new Slider(sc.nextInt(), sc.nextInt(), sc.nextInt(), sc.nextInt()));
      int sx = sc.nextInt(), sy = sc.nextInt();

      while (true) {
         Integer maxYBelow = null;
         Slider whichSlider = null;
         for (Slider s : sliders) {
            Integer yHit = s.hit(sx, sy);
            if (yHit != null && (maxYBelow == null || yHit > maxYBelow)) {
               maxYBelow = yHit;
               whichSlider = s;
            }
         }
         if (maxYBelow == null) {
            System.out.println(sx + " 0");
            return;
         }
         // Ball lands on (sx, maxYBelow)
         sx = sx;
         sy = maxYBelow;
         // Slide to the other end of the slider
         int[] slideTo = whichSlider.otherEnd(sx, sy);
         sx = slideTo[0];
         sy = slideTo[1];
         if (sy == 0) {
            System.out.println(sx + " " + sy);
            return;
         }
      }
   }
}
