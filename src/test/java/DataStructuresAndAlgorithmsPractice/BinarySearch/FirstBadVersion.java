package DataStructuresAndAlgorithmsPractice.BinarySearch;

import org.junit.Test;

public class FirstBadVersion {
    
    @Test
    public void testFirstBadVersion() {
        int n = 5;
        System.out.println(firstBadVesion(n));
    }
    
    public int firstBadVesion(int n) {
        int low = 0, high = n;
        
        while(low<=high) {
            int mid = low + (high-low)/2;
            
            if(isBadVersion(mid)) {
                high = mid -1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    private int firstBadVersion = 4;

    // API provided by LeetCode
    public boolean isBadVersion(int version) {
        return version >= firstBadVersion;
    }
}
