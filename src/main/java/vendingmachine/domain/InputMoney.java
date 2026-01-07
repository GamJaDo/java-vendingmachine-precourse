package vendingmachine.domain;

public class InputMoney {

    private int amount;

    public InputMoney(String amount) {
        validateDigit(amount);
        validatePositive(Integer.parseInt(amount));
        this.amount = Integer.parseInt(amount);
    }

    private void validateDigit(String amount) {
        if (!amount.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 금액은 숫자여야 합니다.");
        }
    }

    private void validatePositive(int amount) {
        if (amount < 1) {
            throw new IllegalArgumentException("[ERROR] 금액은 양수여야 합니다.");
        }
    }

    public int getAmount() {
        return amount;
    }

    public void decreaseAmount(int productPrice) {
        if (this.amount < productPrice) {
            throw new IllegalArgumentException("[ERROR] 투입 금액이 해당 상품의 가격보다 적습니다.");
        }
        this.amount -= productPrice;
    }
}
