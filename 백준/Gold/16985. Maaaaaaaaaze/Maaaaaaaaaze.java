import java.util.*;
import java.io.*;

public class Main {
  static int SIZE = 5, MAX = Integer.MAX_VALUE;
  static int[][][] cube, visited;
  static int[][][][] rotated;
  static int[] order;
  static int answer = MAX, visitNum = 0;

  static int[] dr = {-1, 1, 0, 0, 0, 0};
  static int[] dc = {0, 0, 1, -1, 0, 0};
  static int[] dh = {0, 0, 0, 0, 1, -1};
  
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st;

    cube = new int[SIZE][SIZE][SIZE];
    visited = new int[SIZE][SIZE][SIZE];
    rotated = new int[SIZE][4][SIZE][SIZE];
    order = new int[SIZE];
    
    for(int d=0; d<SIZE; d++){
      for(int r=0; r<SIZE; r++){
        st = new StringTokenizer(br.readLine());
        for(int c=0; c<SIZE; c++) cube[d][r][c] = Integer.parseInt(st.nextToken());
      }
      rotated[d][0] = cube[d];
      for (int k=1; k<4; k++){
        rotated[d][k] = rotate(rotated[d][k-1]);
      }
    }

    dfs(0, 0);
    System.out.println(answer == MAX ? -1 : answer);
  }

  private static void dfs(int k, int mask){
    if(k == SIZE){
      calc();
      return;
    }

    for (int i=0; i<SIZE; i++){
      if((mask & (1<<i)) > 0) continue;
      order[k] = i;
      dfs(k+1, mask | (1<<i));
      if (answer == 12) return;
    }
  }

  private static void calc(){
    for (int i=0; i<1024; i++){
      int tmp = i;
      for(int d=0; d<SIZE; d++){
        int rot = tmp%4;
        tmp /= 4;
        cube[d] = rotated[order[d]][rot];
      }
      answer = Math.min(answer, bfs());
      if(answer == 12) return;
    }
  }

  private static int bfs(){
    if(cube[0][0][0] == 0 || cube[SIZE-1][SIZE-1][SIZE-1] == 0) return MAX;

    visitNum++;
    ArrayDeque<int[]> queue = new ArrayDeque<>();
    visited[0][0][0] = visitNum;
    queue.offer(new int[]{0, 0, 0, 0});

    while (!queue.isEmpty()){
      int[] curr = queue.poll();
      int h = curr[0];
      int r = curr[1];
      int c = curr[2];
      int dist = curr[3];
      for(int d=0; d<6; d++){
        int nh=h+dh[d], nr=r+dr[d], nc=c+dc[d];
        if(nr<0 || nr>=SIZE || nc<0 || nc>=SIZE || nh<0 || nh>=SIZE) continue;
        if(visited[nh][nr][nc] == visitNum || cube[nh][nr][nc] == 0) continue;
        if(nh == SIZE-1 && nr == SIZE-1 && nc == SIZE-1) return dist+1;
        visited[nh][nr][nc] = visitNum;
        queue.offer(new int[]{nh, nr, nc, dist+1});
      }
    }
    return MAX;
  }

  private static int[][] rotate(int[][] arr){
    int[][] ret = new int[SIZE][SIZE];
    for(int r=0; r<SIZE; r++){
      for(int c=0; c<SIZE; c++){
        ret[r][c] = arr[SIZE-c-1][r];
      }
    }
    return ret;
  }
}

/*

4^5 * 5!
1024 * 120

123
456
789

741
852
963

*/