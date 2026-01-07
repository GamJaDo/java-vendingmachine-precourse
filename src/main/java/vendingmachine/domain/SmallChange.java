package vendingmachine.domain;

import java.util.List;

public class SmallChange {

    private final int smallChange;
    private final List<Integer> coins;

    public SmallChange(String inputSmallChange) {
        validateDigit(inputSmallChange);
        validatePositive(Integer.parseInt(inputSmallChange));
        coins = Coin.randomCoins(Integer.parseInt(inputSmallChange));
        this.smallChange = Integer.parseInt(inputSmallChange);
    }

    private void validateDigit(String inputSmallChange) {
        if (!inputSmallChange.matches("\\d+")) {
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

    public List<Integer> getCoins() {
        return coins;
    }

    public void printSmallChange(int inputMoney) {
        for (int i=0; i<coins.size(); i++) {
            if (coins.get(i) * Coin.readCoinAmount(i+1) == 0) {
                continue;
            }
            while (coins.get(i) * Coin.readCoinAmount(i+1) > inputMoney) {
                coins.set(i, coins.get(i) - 1);
            }
            System.out.println(Coin.readCoinAmount(i+1) + "원 - " + coins.get(i) + "개");
        }
    }
}
