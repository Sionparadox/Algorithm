import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int s = 0;
      for (int i=0; i<5; i++) {
        int _input = Integer.parseInt(br.readLine());
        s += _input < 40 ? 40 : _input;
      }
      System.out.println(s/5);
    }
}