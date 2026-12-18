package thread;

import java.time.LocalTime;

public class DigitalClockApp {
   
    static  int hour = 0;
    static  int minute = 0;
    static  int second = 0;

    public static void main(String[] args) {
        LocalTime currentTime = LocalTime.now();
        hour = currentTime.getHour();
        minute = currentTime.getMinute();
        second = currentTime.getSecond();

        Thread hourThread = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(3600000); 
                    hour = (hour + 1) % 24; 
                } catch (InterruptedException e) {
                    break;
                }
            }
        });

        Thread minuteThread = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(60000); 
                    minute = (minute + 1) % 60; 
                } catch (InterruptedException e) {
                    break;
                }
            }
        });

        Thread secondThread = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(1000); 
                    second = (second + 1) % 60; 
                    
                 
                    String timeString = String.format("%02d:%02d:%02d", hour, minute, second);
                    System.out.print("\nCurrent Time thread: " + timeString);
                } catch (InterruptedException e) {
                    break;
                }
            }
        });


        hourThread.start();
        minuteThread.start();
        secondThread.start();
    }
}
