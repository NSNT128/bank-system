public class Utility {
    public static void wait(int milliseconds) {
        //a utility method for using Thread.sleep in any line of code
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
