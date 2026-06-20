//SDE sheet questions challenge

/* nth root of a number btana h hmee

tera dimaag khega but binary search to element dhoodne me kaam ata h isme kseee aegaaa so it also helps in search space monotonic in nature either inc or decreasing
iska mtlb yee h for eg 1 cube hoga 1, 2^3 is 8, 3^3 is 27 so jse hi value bdhti jariii h vse hi hmara function bhi bdhte jaara h hence this is monotically increasing and decreasing func b ese hi hote h

search space dhoondo ab: eg n=3 and m=27 to search space hoga 1 to 27 .....and this will be higher and lower bound and simple binary search bss ek change rkhnaa bhaii ki mid-1 ya mid+1 ni krnaa
mid ko bhi include krnaa orr kb tk shrink krna h ? jb tk diff bw high and low  high-low>1e-6

why?: kyuki isme hum equal check ni krre bhaii rather we are just having check ki bsss hmara ans converge hora ho left and right ka diff km hora ho if +1 krdega to value bht aage chli jaegiii and suppose 3 ni h value to zruri thodi 4 hogi
aisa bhi to hoskta h ki 3.122 hojaee hence just focus on minimising difference agar normal numbers hotee to krletee bhaii hm

//code for normal numbers
class Solution {

    public long power(long base, int n, long m) {
        long ans = 1;

        for (int i = 0; i < n; i++) {
            ans *= base;

            // prevent overflow and unnecessary multiplication
            if (ans > m) {
                return ans;
            }
        }

        return ans;
    }

    public int NthRoot(int n, int m) {

        int low = 1;
        int high = m;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            long val = power(mid, n, m);

            if (val == m) {
                return mid;
            } 
            else if (val < m) {
                low = mid + 1;
            } 
            else {
                high = mid - 1;
            }
        }

        return -1;
    }
}


//for double one

class Solution {

    public double nthRoot(int n, int m) {

        double low = 1;
        double high = m;

        double eps = 1e-7; // precision

        while (high - low > eps) {

            double mid = low + (high - low) / 2.0;

            if (Math.pow(mid, n) < m) {
                low = mid;
            } else {
                high = mid;
            }
        }

        return low;
    }

    public static void main(String[] args) {
        Solution obj = new Solution();

        System.out.println(obj.nthRoot(3, 27)); // 3.0
        System.out.println(obj.nthRoot(3, 10)); // 2.154434...
        System.out.println(obj.nthRoot(2, 50)); // 7.071067...
    }
}

tc: 0(n (multiply function) * logm*10^d --- d based on number of decimal places if .1 check krre yaa 6 decimal krre aisa kchh) hogaa and also

class Solution {
    public int mySqrt(int x) {

        int low=0;
        int high=x;
        int mid=low;

        while(low<=high){
            mid=low+(high-low)/2;
            long val=1L*mid*mid;
            if(val==x) return mid;
            else if(val<x){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }

        return high;


        
    }
}

good question it was taught me how to handle 0, and how to handle floor one it was lc 69
 */