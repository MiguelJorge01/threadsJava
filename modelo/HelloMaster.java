package modelo;

import atividade.HelloFromThread;

public class HelloMaster {

    public void letsGetSomeHellos(){

        int num_threads = Runtime.getRuntime().availableProcessors();

        Thread[] th = new Thread[num_threads];
        for (int i = 0; i < num_threads; i++) {
            th[i] = new Thread(new HelloFromThread(i));
            th[i].start();
        }
    }
}