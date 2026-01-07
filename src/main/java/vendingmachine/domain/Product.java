package vendingmachine.domain;

public class Product {

    private String name;
    private int price;
    private int count;

    public Product(String name, int price, int count) {
        this.name = name;
        this.price = price;
        this.count = count;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getCount() {
        return count;
    }

    public void decreaseCount() {
        if (this.count < 1) {
            throw new IllegalArgumentException("[ERROR] 해당 상품이 소진되었습니다.");
        }
        this.count -= 1;
    }
}
