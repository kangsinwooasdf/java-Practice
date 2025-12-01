public class Buyer {
    private int money;

    public Buyer(int money) {
        this.money = money;
    }

    public int getMoney() { return money; }

    public void buy(Menu menu) {
        if(money < menu.getPrice()) {
            System.out.println("잔액이 부족합니다.");
            return;
        }

        money -= menu.getPrice();
        System.out.printf(">> %s 주문 완료! (남은 잔액: %d)%n", menu.getName(), getMoney());
    }
}
