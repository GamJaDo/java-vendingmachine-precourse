package vendingmachine.domain;

public class SmallChange {

    private final int smallChange;
    private final int[] coins;

    public SmallChange(String inputSmallChange) {
        validateDigit(inputSmallChange);
        validatePositive(Integer.parseInt(inputSmallChange));
        coins = Coin.randomCoins(Integer.parseInt(inputSmallChange));
        this.smallChange = Integer.parseInt(inputSmallChange);
    }

    private void validateDigit(String inputSmallChange) {
        if (inputSmallChange.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 금액은 숫자여야 합니다.");
        }
    }

    private void validatePositive(int inputSmallChange) {
        if (inputSmallChange < 1) {
            throw new IllegalArgumentException("[ERROR] 금액은 양수여야 합니다.");
        }
    }

    public int getSmallChange() {
        return smallChange;
    }

    public int[] getCoins() {
        return coins;
    }
}
