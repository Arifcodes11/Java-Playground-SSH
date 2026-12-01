package finance.bean.lifecycle.p5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BankMgmt {

	@Autowired
	Bank bank;

	public void showInfo() {
		System.out.println("BankMgmt.showInfo()....");
		bank.openBank();
	}
}
