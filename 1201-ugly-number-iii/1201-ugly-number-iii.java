class Solution {

    private long gcd(long a, long b){
        while(b != 0){
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a; 
    }

    private long lcm(long a, long b){
        return (a / gcd(a,b)) * b;
    }

    private long count(long x, long a, long b, long c, long ab, long ac, long bc, long abc){
        return x/a + x/b + x/c - x/ab - x/ac - x/bc + x/abc;
    }


    public int nthUglyNumber(int n, int a, int b, int c) {

        long ab = lcm(a,b);
        long ac = lcm(a,c);
        long bc = lcm(b,c);


        long abc = lcm(a, bc);

        long left = 1;
        long right = 2_000_000_000L;

        while(left < right){
            long mid = left + (right - left) / 2;

            long total = count(mid, a, b, c, ab, ac, bc, abc);

            if(total >= n){
                right = mid;
            }else{
                left = mid+1;
            }
        }

        return (int) left;

        // int count = 0;

        // for (int i = 1;; i++) {
        //     if (i % a == 0 ||
        //             i % b == 0 ||
        //             i % c == 0) {

        //         count++;
        //     }
        //     if (count == n) {
        //         return i;
        //     }
        // }
    }
}