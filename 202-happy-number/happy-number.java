class Solution {
    public boolean isHappy(int n) {

        if (n <= 0) {
            return false;
        }

        while (n != 1 && n != 4) {

            int b = 0;

            while (n > 0) {
                int a = n % 10;
                b += a * a;
                n /= 10;
            }

            n = b;
        }

        if (n == 1) {
            return true;
        } else {
            return false;
        }
    }
}