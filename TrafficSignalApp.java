package thread;
public class TrafficSignalApp {
   
    static String currentLight = "RED";
    static int timeRemaining = 10; 

    public static void main(String[] args) {

        Thread signalControllerThread = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    Thread.sleep(1000); 
                    timeRemaining--;
                    if (timeRemaining <= 0) {
                        switch (currentLight) {
                            case "RED":
                                currentLight = "GREEN";
                                timeRemaining = 12; 
                                break;
                            case "GREEN":
                                currentLight = "YELLOW";
                                timeRemaining = 3;  
                                break;
                            case "YELLOW":
                                currentLight = "RED";
                                timeRemaining = 10; 
                                break;
                        }
                    }
                } catch (InterruptedException e) {
                    break;
                }
            }
        });

        Thread displayThread = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    String signal = currentLight;
                    int secondsLeft = timeRemaining;

                    System.out.printf("\n SIGNAL:%s  %d seconds", signal, secondsLeft);
                    
                    Thread.sleep(1000); 
                } catch (InterruptedException e) {
                    break;
                }
            }
        });

        signalControllerThread.start();
        displayThread.start();
    }
}
