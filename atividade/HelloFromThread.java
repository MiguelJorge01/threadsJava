package atividade;

public class HelloFromThread implements Runnable {
    private int id;
    
    public HelloFromThread(int id) {
        this.id = id;
    }


    public void executar() {
        System.out.println("Hello from Thread " + this.id);
    }

    @Override
    public void run() {
        executar();
    }
}