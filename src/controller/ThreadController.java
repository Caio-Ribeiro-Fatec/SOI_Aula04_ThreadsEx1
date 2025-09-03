package controller;

public class ThreadController extends Thread {

    public void run() {
        int id = (int) getId(); // rodando JDK 11, entao getId e o metodo utilizado
        System.out.println("ThreadID: " + id);
    }
}
