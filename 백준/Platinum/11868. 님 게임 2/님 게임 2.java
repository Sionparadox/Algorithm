import java.util.*;
import java.io.*;

public class Main {
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int N = Integer.parseInt(br.readLine());
    StringTokenizer st = new StringTokenizer(br.readLine());
    
    int S = 0;
    for (int i=0; i<N; i++){
      int k = Integer.parseInt(st.nextToken());
      S ^= k;
    }
    System.out.println(S != 0 ? "koosaga" : "cubelover");
  }

}

