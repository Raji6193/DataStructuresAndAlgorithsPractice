package DataStructuresAndAlgorithmsPractice.Stack;

import org.junit.Test;

import java.util.Stack;

public class CrawlerLogFolder {

    @Test
    public void test() {
        String[] logs = {"d1/", "d2/", "../", "d21/", "./"};
        System.out.println(minOperations(logs));
    }

    @Test
    public void test1() {
        String[] logs = {"./", "../", "./"};
        System.out.println(minOperations(logs));
    }

    @Test
    public void test2() {
        String[] logs = {"./", "ho3/", "tl8/"};
        System.out.println(minOperations(logs));
    }


    public int minOperations(String[] logs) {
        Stack<String> stack = new Stack<>();
        for (int i = 0; i < logs.length; i++) {
            if (!stack.isEmpty() && logs[i].equals("../")) {
                stack.pop();
            } else if (!stack.isEmpty() && logs[i].equals("./"))
                continue;
            else if (!logs[i].equals("./") && !logs[i].equals("../"))
                stack.push(logs[i]);
        }
        return stack.size();
    }
}