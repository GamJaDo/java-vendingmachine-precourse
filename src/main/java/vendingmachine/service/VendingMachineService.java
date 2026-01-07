package vendingmachine.service;

import java.util.List;
import vendingmachine.domain.Product;

public class VendingMachineService {

    public int getMinProductPrice(List<Product> products) {
        int minProductPrice = -1;
        for (Product product : products) {
            if (minProductPrice < product.getPrice()) {
                minProductPrice = product.getPrice();
            }
        }
        return minProductPrice;
    }

    public boolean outStocks(List<Product> products) {
        for (Product product : products) {
            if (!(product.getCount() == 0)) {
                return false;
            }
        }
        return true;
    }

    public int existenceProduct(String productName, List<Product> products) {
        for (Product product : products) {
            if (productName.equals(product.getName())) {
                product.decreaseCount();
                return product.getPrice();
            }
        }
        throw new IllegalArgumentException("[ERROR] 존재하지 않는 상품입니다.");
    }
}
