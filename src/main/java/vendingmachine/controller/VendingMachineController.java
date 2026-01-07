package vendingmachine.controller;

import vendingmachine.domain.SmallChange;
import vendingmachine.view.InputView;
import vendingmachine.view.OutputView;

public class VendingMachineController {

    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    public void run() {
        SmallChange smallChange = readSmallChangeTry();
        outputView.printPossessionCoin(smallChange);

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
}
