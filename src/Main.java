public class Main {
//1.B
//2.B
//3.B
//4.B
//5.B
//6.B
//7.B
//8.C
//9.A
//10.B
//11.B
//12.B
//13.A
//14.A
//15.B
    static void main(String[] args) {
    Thread t = new Thread(new RunnableThread());
    t.start();

    NewThread t1 = new NewThread();
    t1.start();
        int[] arr = {3, 7, 2, 9, 5};
        System.out.println(findMax(arr));

    }

    public static int findMax(int [] arr){
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }
}

class RunnableThread implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
    }
}

class NewThread extends Thread {
    @Override
    public void run() {
            System.out.println("Thread is running");
    }
}

