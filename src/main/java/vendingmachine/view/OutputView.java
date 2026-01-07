package vendingmachine.view;

import java.util.List;
import vendingmachine.domain.Coin;
import vendingmachine.domain.InputMoney;
import vendingmachine.domain.SmallChange;

public class OutputView {

    public void printPossessionCoin(SmallChange smallChange) {
        List<Integer> coins = smallChange.getCoins();

        System.out.println("\n자판기가 보유한 동전");
        for (int i=0; i<coins.size(); i++) {
            System.out.println(Coin.readCoinAmount(i+1) + "원 - " + coins.get(i) + "개");
        }
    }

    public void printInputMoney(InputMoney inputMoney) {
        System.out.println("\n투입 금액: " + inputMoney.getAmount() + "원");
    }

    public void printSmallChange(SmallChange smallChange, InputMoney inputMoney) {
        System.out.println("잔돈");

        if (smallChange.getSmallChange() >= inputMoney.getAmount()) {
            smallChange.printSmallChange(inputMoney.getAmount());
            return;
        }

        List<Integer> coins = smallChange.getCoins();
        for (int i = 0; i < coins.size(); i++) {
            if (coins.get(i) == 0) {
                continue;
            }
            System.out.println(Coin.readCoinAmount(i + 1) + "원 - " + coins.get(i) + "개");
        }
    }
}
