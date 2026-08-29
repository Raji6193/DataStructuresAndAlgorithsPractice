package DataStructuresAndAlgorithmsPractice.Recursion;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class PermutationOfSring {
    // TC O(n*n!) SC O(n)
    /* Important for interview
    s= abc
    o/p abc, acb, bac, bca, cab, cba
     */

    // Back tracking is a technique
    @Test
    public void test() {
        String s = "ABC";
        System.out.println(strPermutation(s));
    }

    public List<String> strPermutation(String s) {
        ArrayList<String> ans = new ArrayList<>();
        permutationHelper(s, 0, s.length() - 1, ans);
        return ans;
    }

    public void permutationHelper(String s, int l, int r, List<String> list) {
        if (l == r) {
            list.add(s);
            return;
        }
        for (int i = l; i <= r; i++) {
            s = swap(l, i, s); // ABC -> ACB
            permutationHelper(s, l + 1, r, list);
            // below swap is done as part of back tracking
            s = swap(l, i, s); // ACB ->ABC
        }
    }

    public String swap(int l, int r, String s) {
        char[] ch = s.toCharArray();
        char temp = ch[l];
        ch[l] = ch[r];
        ch[r] = temp;
        return String.valueOf(ch);
    }
}
