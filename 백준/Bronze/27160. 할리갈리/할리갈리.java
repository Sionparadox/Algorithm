import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st;
      int N = Integer.parseInt(br.readLine());
      HashMap<String, Integer> map = new HashMap<>();
      for(int i=0; i<N; i++){
        st = new StringTokenizer(br.readLine());
        String fruit = st.nextToken();
        int k = Integer.parseInt(st.nextToken());
        map.put(fruit, map.getOrDefault(fruit, 0)+k);
      }
      String answer = "NO";
      for (int value:map.values()){
        if(value == 5) answer = "YES";
      }
      System.out.println(answer);
    }
}