import java.util.*;
import java.io.*;

public class Main {
  static int N, answer;
  static int[] health, power;
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st;
    N = Integer.parseInt(br.readLine());
    health = new int[N];
    power = new int[N];
    for(int i=0; i<N; i++){
      st = new StringTokenizer(br.readLine());
      health[i] = Integer.parseInt(st.nextToken());
      power[i] = Integer.parseInt(st.nextToken());      
    }
    backTrack(0, 0);
    System.out.println(answer);
  }

  private static void backTrack(int idx, int broken){
    if(idx == N){
      answer = Math.max(answer, broken);
      return;
    }

    if(health[idx]<=0){
      backTrack(idx+1, broken);
      return;
    }

    boolean flag = false;

    for(int i=0; i<N; i++){
      if(idx == i || health[i]<=0) continue;
      health[i] -= power[idx];
      health[idx] -= power[i];
      int cnt = 0;
      if(health[i]<=0) cnt++;
      if(health[idx]<=0) cnt++;
      backTrack(idx+1, broken + cnt);
      health[i]+= power[idx];
      health[idx] += power[i];
      flag = true;
    }
    if (!flag) backTrack(idx+1, broken);
  }

}