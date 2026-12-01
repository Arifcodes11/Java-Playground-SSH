package finance.bean.lifecycle.p1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AccountMgmt {

	@Autowired
	Account account;
	
	public void showInfo() {
		System.out.println("AccountMgmt.showInfo()");
		account.openAccount();
	}
}
