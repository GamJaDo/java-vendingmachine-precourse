package vendingmachine.controller;

import java.util.List;
import vendingmachine.domain.InputMoney;
import vendingmachine.domain.Product;
import vendingmachine.domain.SmallChange;
import vendingmachine.view.InputView;
import vendingmachine.view.OutputView;

public class VendingMachineController {

    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    public void run() {
        SmallChange smallChange = readSmallChangeTry();

        outputView.printPossessionCoin(smallChange);

        List<Product> products = readProductsTry();
        InputMoney inputMoney = readInputMoneyTry();
    }

    private SmallChange readSmallChangeTry() {
        while (true) {
            try {
                return inputView.readSmallChange();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private List<Product> readProductsTry() {
        while (true) {
            try {
                return inputView.readProducts();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private InputMoney readInputMoneyTry() {
        while (true) {
            try {
                return inputView.readInputMoney();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
