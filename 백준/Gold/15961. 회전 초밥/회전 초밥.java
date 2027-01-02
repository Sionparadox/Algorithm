import java.util.*;
import java.io.*;

public class Main {
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    int N = Integer.parseInt(st.nextToken());
    int d = Integer.parseInt(st.nextToken());
    int k = Integer.parseInt(st.nextToken());
    int c = Integer.parseInt(st.nextToken());
    int[] sushi = new int[N];
    for (int i=0; i<N; i++) sushi[i] = Integer.parseInt(br.readLine());
    int diversity = 0;
    int[] cnt = new int[d+1];

    for(int i=0; i<k; i++){
      if(cnt[sushi[i]]++ == 0) diversity++;
    }

    int answer = diversity + (cnt[c] == 0 ? 1 : 0);
    for(int s=1; s<N; s++){
      int e = (s+k-1)%N;
      if(--cnt[sushi[s-1]] == 0) diversity--;
      if(cnt[sushi[e]]++ == 0) diversity++;
      answer = Math.max(answer, diversity+(cnt[c] == 0 ? 1 : 0));
    }
    System.out.println(answer);
  }
}