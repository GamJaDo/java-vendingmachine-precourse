package vendingmachine.controller;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Arrays;
import vendingmachine.domain.Coin;
import vendingmachine.domain.SmallChange;
import vendingmachine.view.InputView;

public class VendingMachineController {

    private final InputView inputView = new InputView();

    public void run() {
        //SmallChange smallChange = readSmallChangeTry();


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
