package DataStructuresAndAlgorithmsPractice.Hashing;

import org.junit.Test;

import java.util.Arrays;

public class CountFrequenciesOfChars {
    @Test
    public void testCountFrequenciesOfChars() {
        String str = "hscfhgfdgdshresgnhf";
        countFrequenciesOfChars(str);
    }

    @Test
    public void testCountFrequenciesOfInt() {
        int[] nums = {1, 2, 3, 4, 9, 2, 4};
        countFrequenciesOfInt(nums);
    }

    public void countFrequenciesOfChars(String str) {
        int[] ascii = new int[26];

        for (int i = 0; i < str.length(); i++) {
            if (Character.isLowerCase(str.charAt(i))) {
                ascii[str.charAt(i) - 'a']++;
            }
        }
        System.out.println(Arrays.toString(ascii));
    }

    public void countFrequenciesOfInt(int[] nums) {
        int[] ascii = new int[10];

        for (int i = 0; i < nums.length; i++) {
            ascii[nums[i]]++;
        }
        System.out.println(Arrays.toString(ascii));
    }
}
        
