import java.util.*;
import java.io.*;

public class Main {
  static StringBuilder sb;
  static int N;
  
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    N = Integer.parseInt(br.readLine());
    sb = new StringBuilder();

    for(int i:new int[]{2, 3, 5, 7}){
      dfs(i, 1);
    }

    System.out.print(sb);
  }

  private static void dfs(int n, int k){
    if(k == N) {
      sb.append(n).append("\n");
      return;
    }

    for (int i=1; i<10; i+=2){
      int nxt = n*10+i;
      if(isPrime(nxt)) dfs(nxt, k+1);
    }
  }

  private static boolean isPrime(int k){
    if (k<2) return false;

    for(int i=2; i*i <= k; i++) if(k % i == 0) return false;
    return true;
  }
}

/*
8자리 : 1억
*/