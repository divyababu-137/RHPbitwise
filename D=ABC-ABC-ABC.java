import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String s = sc.next();

        int ac = 0, bc = 0, cc = 0;
        int st = 0, end = n;
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (ch == 'A') ac++;
            else if (ch == 'B') bc++;
            else cc++;

            if (ac > 0 && bc > 0 && cc > 0) {
                st = i + 1;
                break;
            }
        }
        ac = 0;bc = 0;cc = 0;
        for (int i = n - 1; i >= 0; i--) {
            char ch = s.charAt(i);

            if (ch == 'A') ac++;
            else if (ch == 'B') bc++;
            else cc++;

            if (ac > 0 && bc > 0 && cc > 0) {
                end = i;
                break;
            }
        }

        long ans = 0;ac = 0;bc = 0;cc = 0;
        int left = st;
        for (int right = st; right < end; right++) {
            char ch = s.charAt(right);

            if (ch == 'A') ac++;
            else if (ch == 'B') bc++;
            else cc++;

            while (ac > 0 && bc > 0 && cc > 0) {
                ans += end - right;

                char removed = s.charAt(left);

                if (removed == 'A') ac--;
                else if (removed == 'B') bc--;
                else cc--;

                left++;
            }
        }

        System.out.println(ans);
    }
}
