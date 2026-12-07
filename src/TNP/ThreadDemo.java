package TNP;

public class ThreadDemo extends Thread{

    public void run(){
        System.out.println("Inside run method");
    }

    static void main() {
        ThreadDemo t1 = new ThreadDemo();
        ThreadDemo t2 = new ThreadDemo();
        ThreadDemo t3 = new ThreadDemo();
        System.out.println("t1 Priority "+t1.getPriority());
        System.out.println("t2 Priority "+t2.getPriority());
        System.out.println("t3 Priority "+t3.getPriority());
    }
}
