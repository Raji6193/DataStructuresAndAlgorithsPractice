package DataStructuresAndAlgorithmsPractice.Queue;

import org.junit.Test;

import java.util.PriorityQueue;

public class FindKthLargestElementPriorityQueue {

    /*
    Heap
    to calculate
                left child = 2*i+1
                Right child = 2*i+2
                parent      = (i-1)/2
     */

    @Test
    public void test() {
        int[] nums = {2, 1, 7, 8, 5, 4};
        int k = 3;
        System.out.println(findKthMaxElement(nums, k));
    }

    @Test
    public void test2() {
        int[] nums = {2, 1, 7, 8, 5, 4};
        int k = 3;
        System.out.println(findKthMaxElementNaive(nums, k));
    }

    public int findKthMaxElement(int[] nums, int k) { //TC O(k logn)  SC O(k)
        //min heap
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> a - b);
        //Max heap
//        PriorityQueue<Integer> maxPq = new PriorityQueue<>((a, b) -> b - a);
//        PriorityQueue<Integer> maxPq = new PriorityQueue<>((n1, n2) -> Integer.compare(n2, n1));

        for (int i = 0; i < k; i++) {
            pq.offer(nums[i]);
        }

        for (int i = k; i < nums.length; i++) {
            if (nums[i] > pq.peek()) {
                Integer poll = pq.poll();
                pq.offer(nums[i]);
            }
        }
        return pq.peek();
    }

    public int findKthMaxElementNaive(int[] nums, int k) { //TC O(n logn) SC O(n)
        //min heap
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> a - b);
        //Max heap
//        PriorityQueue<Integer> maxPq = new PriorityQueue<>((a, b) -> b - a);
//        PriorityQueue<Integer> maxPq = new PriorityQueue<>((n1, n2) -> Integer.compare(n2, n1));

        for (int i = 0; i < nums.length; i++) {
            pq.offer(nums[i]);
        }

        for (int i = 0; i < k-1; i++) {
            Integer poll = pq.poll();
        }
        return pq.peek();
    }
}
