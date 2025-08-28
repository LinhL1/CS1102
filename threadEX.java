import java.util.ArrayList;
import java.util.Arrays;

public class threadEX implements Runnable{
    public static void main(String[] args) {
        ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(0, 2, 4, 8, 10));
        ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(16, 17, 18, 19, 20));

        Runnable task1 = new threadEX(list1);
        Runnable task2 = new threadEX(list2);

        Thread thread1 = new Thread(task1);
        Thread thread2 = new Thread(task2);

        thread1.start();
        thread2.start();
    }

    private ArrayList<Integer> nums;

    // constructor
    public threadEX(ArrayList<Integer> n){
        nums = n;
    }

    public void run(){
         int start = 0;

        for (int i=0; i<3; i++) {
            // synchronize on the list to avoid concurrency issues
            // only one thread at a time can execute this block for the given object.
            synchronized(nums) {  
                nums.add(start + i);
                System.out.println(Thread.currentThread().getName() + " was added " + (start + i) + " to list: " + nums);
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
    }


    }
}

