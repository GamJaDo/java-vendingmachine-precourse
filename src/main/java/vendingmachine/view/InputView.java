package vendingmachine.view;

import vendingmachine.domain.Product;
import vendingmachine.domain.SmallChange;
import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public SmallChange readSmallChange() {
        System.out.println("\n자판기가 보유하고 있는 금액을 입력해 주세요.");
        String inputSmallChange = Console.readLine();

        return new SmallChange(inputSmallChange);
    }

    public Product readProduct() {
        System.out.println("\n상품명과 가격, 수량을 입력해 주세요.");
        String inputProduct = Console.readLine();
        validateHasSemicolon(inputProduct);
        

    }

    private void validateHasSemicolon(String inputProduct) {
        if (!inputProduct.contains(";")) {
            throw new IllegalArgumentException("[ERROR] 구분자 세미콜론(;)이 없습니다.");
        }
    }
}
