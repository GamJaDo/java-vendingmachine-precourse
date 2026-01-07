package vendingmachine.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public enum Coin {
    COIN_500(1, 500),
    COIN_100(2, 100),
    COIN_50(3, 50),
    COIN_10(4, 10);

    private final int number;
    private final int amount;

    Coin(final int number, final int amount) {
        this.number = number;
        this.amount = amount;
    }

    public static int printCoinAmount(int index) {
        for (Coin coin : values()) {
            if (coin.number == index) {
                return coin.amount;
            }
        }
        throw new IllegalArgumentException("[ERROR] 존재하지 않는 동전 입니다.");
    }

    public static List<Integer> randomCoins(int smallChange) {
        List<Integer> coins = List.of(COIN_500.amount, COIN_100.amount, COIN_50.amount, COIN_10.amount);
        List<Integer> result = new ArrayList<>(Arrays.asList(0, 0, 0, 0));

        while (smallChange > 0) {
            int coin = Randoms.pickNumberInList(coins);

            if (smallChange < coin) {
                continue;
            }

            int index = coins.indexOf(coin);
            result.set(index, result.get(index) + 1);
            smallChange -= coin;
        }

        return result;
    }

}
