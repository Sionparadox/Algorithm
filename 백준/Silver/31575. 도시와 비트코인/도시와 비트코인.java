import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st = new StringTokenizer(br.readLine());
      int C = Integer.parseInt(st.nextToken());
      int R = Integer.parseInt(st.nextToken());

      boolean[][] canVisit = new boolean[R][C];
      canVisit[0][0] = true;
      for (int r=0; r<R; r++){
        st = new StringTokenizer(br.readLine());
        for (int c=0; c<C; c++){
          int v = Integer.parseInt(st.nextToken());
          if(v == 0) continue;
          if(c != 0) canVisit[r][c] |= canVisit[r][c-1];
          if(r != 0) canVisit[r][c] |= canVisit[r-1][c];
        }
      }
      System.out.println(canVisit[R-1][C-1] ? "Yes" : "No");
    }
}