import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Buyer buyer = new Buyer(20000);
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println("주문할 메뉴 선택 (국수 / 비빔국수 / 우동 / 종료)");
            String input = sc.next();

            if (input.equals("종료")) break;

            Menu selectMenu = Menu.findByName(input);

            if (selectMenu != null) {
                buyer.buy(selectMenu);
            } else {
                System.out.println("없는 메뉴입니다.");
            }
        }
    }
}