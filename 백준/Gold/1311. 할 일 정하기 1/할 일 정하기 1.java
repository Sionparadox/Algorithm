import java.util.*;
import java.io.*;

public class Main {
  static int INF = 1_000_000_000;

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st;
    int N = Integer.parseInt(br.readLine());
    int[][] cost = new int[N][N];
    for(int i=0; i<N; i++){
      st = new StringTokenizer(br.readLine());
      for(int j=0; j<N; j++){
        cost[i][j] = Integer.parseInt(st.nextToken());
      }
    }

    int[] dp = new int[1<<N];
    Arrays.fill(dp, INF);
    dp[0] = 0;

    for(int mask=0; mask<(1<<N); mask++){
      int i = Integer.bitCount(mask);

      for(int task=0; task<N; task++){
        if((mask&(1<<task))>0) continue;
        int nMask = mask | (1<<task);
        dp[nMask] = Math.min(dp[nMask], dp[mask]+cost[i][task]);
      }
    }
    System.out.println(dp[(1<<N)-1]);
  }
}

/*
dp[i][mask] : i사람까지 mask 일을 시켰을 때 최소값
-> dp[mask]로 압축

*/