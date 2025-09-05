import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

/*   1. ---------------------------------
        int num = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= num; i++) {
            sum += i;
        }
        System.out.println(sum);
*/

/*   2. ---------------------------------
        int kv = sc.nextInt();
        int sum = 0;
        for (int i = 1; i < kv; i += 2) {
            sum += i * i;
        }
        System.out.println(sum);
*/

/*   3. --------- factorial ---------
        int n = sc.nextInt();
        long factorial = 1;
        for (int i = 1; i <= n ; i++) {
            factorial *= i;
        }
        System.out.println(n + " != " + factorial);
*/

/*   4. --------- среднее значение ----------
        double sum = 0;
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            sum += sc.nextInt();
        }
        System.out.printf("%.3f", sum / n);

 */

/*   5. --------- сколько положительных чисел ------
        int num = 0;
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            if (sc.nextInt() > 0) {
                num++;
            }
        }
        System.out.println(num);

 */
    }
}