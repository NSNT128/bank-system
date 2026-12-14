import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        menuHandler menu = new menuHandler();
        menu.showMainMenu(sc);
    }
}
