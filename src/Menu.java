public enum Menu {
    NOODLE("국수", 3000),
    MIXNOODLE("비빔국수", 4000),
    UDONG("우동", 5000);

    private final String name;
    private final int price;

    Menu(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public int getPrice() { return price; }

    public static Menu findByName(String name) {
        for (Menu type : values()) {
            if (type.name.equals(name)) { return type; }
        }
        return null;
    }
}
