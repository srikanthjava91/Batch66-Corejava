package com.enums;

enum OrderStatus {
	PLACED, SHIPPED, DELIVERED, CANCELLED
}

public class TestOrder {

	// Cannot instantiate the type OrderStatus
//	OrderStatus status = new OrderStatus();

	OrderStatus status;

	public TestOrder(OrderStatus status) {
		this.status = status;
	}

	public static void main(String[] args) {
		System.out.println("main method started !");

		TestOrder t1 = new TestOrder(OrderStatus.PLACED);
		t1.show();
	}

	void show() {
		System.out.println("Order Current status : " + status);
	}

}
