package TNP;

public class SetPriority extends Thread {
    public SetPriority(String name){
        super(name);
    }
    @Override
    public void run(){
        try{
            System.out.println("Name = "+this.getName());
            System.out.println("Priority = "+this.getPriority());
        } catch(Exception e){
            System.out.println("Exception "+e);
        }
    }

    static void main() {
        System.out.println("Main Thread Name = "+Thread.currentThread().getName());
        SetPriority t1 = new SetPriority("Thread-1");
        SetPriority t2 = new SetPriority("Thread-2");
        SetPriority t3 = new SetPriority("Thread-3");

        t1.setPriority(2);
        t2.setPriority(3);
        t3.setPriority(5);

        t1.start();
        t2.start();
        t3.start();
    }
}
