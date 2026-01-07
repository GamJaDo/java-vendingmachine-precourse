package vendingmachine.controller;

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

        Product product = readProductTry();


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

    private Product readProductTry() {
        while (true) {
            try {
                return inputView.readProduct();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
