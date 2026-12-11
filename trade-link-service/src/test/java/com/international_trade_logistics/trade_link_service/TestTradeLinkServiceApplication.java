package com.international_trade_logistics.trade_link_service;

import org.springframework.boot.SpringApplication;

public class TestTradeLinkServiceApplication {

	public static void main(String[] args) {
		SpringApplication.from(TradeLinkServiceApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
