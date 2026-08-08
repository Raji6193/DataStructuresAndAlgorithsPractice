package DataStructuresAndAlgorithmsPractice.Queue;

interface queueInf {
    public void add(int val);

    public int delete();

    public int size();

}

public class QueueImpl implements queueInf {
    int[] arr;
    int front, rear;

    public QueueImpl(int size) {
        this.front = -1;
        this.arr = new int[size];
        this.rear = -1;
    }

    public void add(int val) {
        if (rear > arr.length - 1) {
            System.out.println("Queue is full, no iteration possible");
        }
        arr[++rear % arr.length] = val;
        if (front == -1) front = 0;
    }

    public int delete() {
        if (front == -1) {
            System.out.println("Queue is empty so returning the default value");
            return Integer.MIN_VALUE;
        }
        int delete = arr[front];
        arr[front] = 0;
        front = front + 1 % arr.length;
        return delete;
    }

    public int size() {
        return rear + 1 - front;
    }

    public static void main(String[] args) {
        queueInf queue = new QueueImpl(10);

        queue.add(10);
        queue.add(20);
        queue.add(30);
        System.out.println(queue.size());
        queue.delete();
        System.out.println(queue.size());
    }
}
