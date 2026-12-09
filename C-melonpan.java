
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[][] a = new int[n][n];

   
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        int[][] dist = new int[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], -1);
        }

       
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        Queue<int[]> q = new LinkedList<>();


        q.add(new int[]{0, 0});
        dist[0][0] = 0;

  
        while (!q.isEmpty()) {

            int[] curr = q.poll();

            int r = curr[0];
            int c = curr[1];

        
            if (r == n - 1 && c == n - 1) {
                break;
            }

            for (int k = 0; k < 4; k++) {

                int nr = r + dr[k];
                int nc = c + dc[k];

               
                if (nr >= 0 && nr < n &&
                    nc >= 0 && nc < n) {

                    if (dist[nr][nc] == -1) {

                        boolean valid;

                        if (dist[r][c] % 2 == 0) {
                            valid = a[nr][nc] < a[r][c];
                        }

                        else {
                            valid = a[nr][nc] > a[r][c];
                        }

                        if (valid) {

                            dist[nr][nc] = dist[r][c] + 1;

                            q.add(new int[]{nr, nc});
                        }
                    }
                }
            }
        }

      
        if (dist[n - 1][n - 1] == -1) {
            System.out.println(-1);
        } else {
            System.out.println(dist[n - 1][n - 1] + 1);
        }

        sc.close();
    }
}
