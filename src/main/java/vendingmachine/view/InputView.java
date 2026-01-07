package vendingmachine.view;

import java.util.ArrayList;
import java.util.List;
import vendingmachine.domain.InputMoney;
import vendingmachine.domain.Product;
import vendingmachine.domain.SmallChange;
import camp.nextstep.edu.missionutils.Console;
import vendingmachine.service.VendingMachineService;

public class InputView {

    VendingMachineService vendingMachineService = new VendingMachineService();

    public SmallChange readSmallChange() {
        System.out.println("자판기가 보유하고 있는 금액을 입력해 주세요.");
        String inputSmallChange = Console.readLine();
        return new SmallChange(inputSmallChange);
    }

    public List<Product> readProducts() {
        System.out.println("\n상품명과 가격, 수량을 입력해 주세요.");
        String inputProduct = Console.readLine();
        validateHasSemicolon(inputProduct);
        String[] SemicolonDivision = inputProduct.split(";");

        List<Product> products = new ArrayList<>();
        for (String division : SemicolonDivision) {
            validateSquareBrackets(division);
            String parseDivision = parseSquareBrackets(division);
            validateHasComma(parseDivision);
            String[] product = parseDivision.split(",");
            validatePrice(Integer.parseInt(product[1]));
            products.add(new Product(product[0], Integer.parseInt(product[1]),
                Integer.parseInt(product[2])));
        }
        return products;
    }

    public InputMoney readInputMoney() {
        System.out.println("\n투입 금액을 입력해 주세요.");
        String inputMoney = Console.readLine();
        return new InputMoney(inputMoney);
    }

    public void buyProduct(InputMoney inputMoney, List<Product> products) {
        System.out.println("구매할 상품명을 입력해 주세요.");
        String productName = Console.readLine();
        int productPrice = vendingMachineService.existenceProduct(productName, products);
        inputMoney.decreaseAmount(productPrice);
    }

    private void validateHasSemicolon(String inputProduct) {
        if (!inputProduct.contains(";")) {
            throw new IllegalArgumentException("[ERROR] 구분자 세미콜론(;)이 없습니다.");
        }
    }

    private void validateSquareBrackets(String division) {
        if (!division.startsWith("[") || !division.endsWith("]")) {
            throw new IllegalArgumentException("[ERROR] 대괄호([])로 감싸져 있지 않습니다.");
        }
    }

    private String parseSquareBrackets(String division) {
        return division.substring(1, division.length()-1);
    }

    private void validateHasComma(String parseDivision) {
        if (!parseDivision.contains(",")) {
            throw new IllegalArgumentException("[ERROR] 구분자 콤마(,)가 없습니다.");
        }
    }

    private void validatePrice(int price) {
        if (price < 100 || !(price % 10 == 0)) {
            throw new IllegalArgumentException("[ERROR] 상품 가격은 100원 이상, 10원으로 나누어 떨어져야 합니다.");
        }
    }
}
