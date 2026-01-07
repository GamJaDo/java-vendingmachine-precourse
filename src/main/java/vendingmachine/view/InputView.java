package vendingmachine.view;

import vendingmachine.domain.SmallChange;
import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public SmallChange readSmallChange() {
        String inputSmallChange = Console.readLine();

        return new SmallChange(inputSmallChange);
    }
}
