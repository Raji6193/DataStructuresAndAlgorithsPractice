package DataStructuresAndAlgorithmsPractice.Hashing;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class FindAllAnagramOfPIns {

    @Test
    public void testGroupAnagramsWithTarget() {
        String s = "af";
        String p = "be";
        System.out.println(anagramsWithTarget(s, p));
    }

    @Test
    public void testGroupAnagramsWithTarget2() {
        String s = "cbaebabacd";
        String p = "abc";
        System.out.println(anagramsWithTarget(s, p));
    }

    public List<Integer> anagramsWithTarget(String s, String p) {
        HashMap<Character, Integer> pMap = new HashMap<>();
        HashMap<Character, Integer> sMap = new HashMap<>();
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < p.length(); i++) {
            pMap.put(p.charAt(i), pMap.getOrDefault(p.charAt(i), 0) + 1);
            sMap.put(s.charAt(i), sMap.getOrDefault(s.charAt(i), 0) + 1);
        }
        if (sMap.equals(pMap)) list.add(0);
        for (int i = p.length(); i < s.length(); i++) {
            sMap.put(s.charAt(i), sMap.getOrDefault(s.charAt(i), 0) + 1);
            if (sMap.get(s.charAt(i - pMap.size())) > 1)
                sMap.put(s.charAt(i - pMap.size()), sMap.getOrDefault(s.charAt(i - pMap.size()), 0) - 1);
            else
                sMap.remove(s.charAt(i - pMap.size()));
            if (sMap.equals(pMap)) list.add(i-p.length()+1);
        }
        return list;
    }
}
