package vendingmachine.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public enum Coin {
    COIN_500(500),
    COIN_100(100),
    COIN_50(50),
    COIN_10(10);

    private final int amount;

    Coin(final int amount) {
        this.amount = amount;
    }


    public static int[] randomCoins(int smallChange) {
        List<Integer> coins = List.of(COIN_500.amount, COIN_100.amount, COIN_50.amount, COIN_10.amount);
        int[] result = new int[coins.size()];

        while (smallChange > 0) {
            int coin = Randoms.pickNumberInList(coins);

            if (smallChange < coin) {
                continue;
            }

            int index = coins.indexOf(coin);
            result[index] += 1;
            smallChange -= coin;
        }

        return result;
    }

}
