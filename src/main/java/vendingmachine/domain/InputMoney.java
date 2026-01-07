package vendingmachine.domain;

public class InputMoney {

    private final int amount;

    public InputMoney(String amount) {
        validateDigit(amount);
        this.amount = Integer.parseInt(amount);
    }

    private void validateDigit(String inputSmallChange) {
        if (!inputSmallChange.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 금액은 숫자여야 합니다.");
        }
    }
}
