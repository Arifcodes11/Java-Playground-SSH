package finance.bean.lifecycle.p2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProductMgmt {

	@Autowired
	Product product;

	public void showInfo() {
		System.out.println("ProductMgmt.showInfo()");
		product.openProduct();
	}
}
