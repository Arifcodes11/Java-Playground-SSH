package com.beanscope.practice05;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		ApplicationContext container = new AnnotationConfigApplicationContext(WalletConfig.class);

		Wallet wallet1 = container.getBean(Wallet.class);
		Wallet wallet2 = container.getBean(Wallet.class);

		WalletService service = container.getBean(WalletService.class);
		
		service.addMoney(wallet1, 1000);

        System.out.println("Wallet 1:");
        wallet1.showBalance();

        System.out.println("Wallet 2:");
        wallet2.showBalance();
        System.out.println(wallet1 == wallet2);
	}
}
