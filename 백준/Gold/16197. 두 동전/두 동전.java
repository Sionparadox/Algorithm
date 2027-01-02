import java.util.*;
import java.io.*;

public class Main {
  static int N, M;
  static int[][] board;
  static int[] dr = new int[] {-1, 1, 0, 0};
  static int[] dc = new int[] {0, 0, -1, 1};

  static class State{
    int r1, c1, r2, c2, moveCnt;
    public State(int pos1, int pos2, int moveCnt){
      r1 = pos1/M;
      c1 = pos1%M;
      r2 = pos2/M;
      c2 = pos2%M;
      this.moveCnt = moveCnt;
    }
  }
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    N = Integer.parseInt(st.nextToken());
    M = Integer.parseInt(st.nextToken());
    board = new int[N][M];
    int[] pos = new int[2];
    int pIdx = 0;

    for(int r=0; r<N; r++){
      String row = br.readLine();
      for(int c=0; c<M; c++){
        if(row.charAt(c) == '#') board[r][c] = 1;
        if(row.charAt(c) == 'o') pos[pIdx++] = r*M+c;
      }
    }

    boolean[][] visited = new boolean[N*M][N*M];
    ArrayDeque<State> queue = new ArrayDeque<>();
    visited[pos[0]][pos[1]] = true;
    queue.offer(new State(pos[0], pos[1], 0));
    int answer = -1;

    OUT: while(!queue.isEmpty()){
      State curr = queue.poll();
      int r1 = curr.r1;
      int c1 = curr.c1;
      int r2 = curr.r2;
      int c2 = curr.c2;
      int k = curr.moveCnt;
      if(k == 10) continue;

      for(int d=0; d<4; d++){
        int nr1=r1+dr[d], nc1=c1+dc[d];
        int nr2=r2+dr[d], nc2=c2+dc[d];
        
        if(isOut(nr1, nc1) ^ isOut(nr2, nc2)){
          answer = k+1;
          break OUT;
        }
        if(isOut(nr1, nc1) && isOut(nr2, nc2)) continue;
        if(board[nr1][nc1] == 1){
          nr1 = r1;
          nc1 = c1;
        }
        if(board[nr2][nc2] == 1){
          nr2 = r2;
          nc2 = c2;
        }
        int p1 = nr1*M+nc1, p2=nr2*M+nc2;
        if(visited[p1][p2]) continue;
        visited[p1][p2] = true;
        queue.offer(new State(p1, p2, k+1));
      }
    }
    System.out.println(answer);
  }

  private static boolean isOut(int r, int c){
    return r<0 || r>=N || c<0 || c>=M;
  }
}

/*
*/