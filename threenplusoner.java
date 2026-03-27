
/*java program to 3N+1  between two interval and maxcount */

import java.util.Scanner;

public class threenplusoner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int n = Math.min(a, b);
        int m = Math.max(a, b);
        int maxcount = 0;
        int count = 0;
        for (int j = n; j <= m; j++) {
            int i = j;
            for (;;) {
                if (i == 1) {
                    count++;
                    break;
                }
                if (i % 2 == 0) {
                    i = i / 2;
                    count++;
                } else {
                    i = (i * 3) + 1;
                    count++;
                }
            }
            maxcount = Math.max(maxcount, count);
            count = 0;
        }
        System.out.println(n + " " + m + " " + maxcount);
        sc.close();
    }
}
