
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        char[][] grid = new char[n][m];

        int sr = 0, scol = 0;
        int er = 0, ecol = 0;

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {

                grid[i][j] = sc.next().charAt(0);

                if(grid[i][j] == 'R') {
                    sr = i;
                    scol = j;
                }

                if(grid[i][j] == 'C') {
                    er = i;
                    ecol = j;
                }
            }
        }

        int[][] dist = new int[n][m];

        for(int i = 0; i < n; i++) {
            Arrays.fill(dist[i], -1);
        }


        int[] dr = {-1,-1,-1,0,0,1,1,1};
        int[] dc = {-1,0,1,-1,1,-1,0,1};

        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{sr, scol});
        dist[sr][scol] = 0;

        while(!q.isEmpty()) {

            int[] curr = q.poll();

            int r = curr[0];
            int c = curr[1];

            if(r == er && c == ecol) {
                break;
            }

            for(int k = 0; k < 8; k++) {

                int nr = r + dr[k];
                int nc = c + dc[k];

                if(nr >= 0 && nr < n &&
                   nc >= 0 && nc < m) {

                    if(grid[nr][nc] != '1' &&
                       dist[nr][nc] == -1) {

                        dist[nr][nc] = dist[r][c] + 1;

                        q.add(new int[]{nr,nc});
                    }
                }
            }
        }

        System.out.println(dist[er][ecol]);
    }
}
