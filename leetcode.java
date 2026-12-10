public class leetcode {
    public static int leetcode(String[] args){
        int num = Integer.parseInt(args[0]);
        int count = 0;
        int a = num;
        while (a > 0) {
            int digit = a % 10;
            if (num % digit == 0) {
                count++;
            }
            a /= 10;
        }
        return count;
    }
}