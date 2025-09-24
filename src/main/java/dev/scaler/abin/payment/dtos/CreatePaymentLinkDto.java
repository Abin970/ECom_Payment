package dev.scaler.abin.payment.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreatePaymentLinkDto {
	
	private Long amount;
	private String orderId;
	private String phoneNumber;
	private String name;
	private String email;
	
	public CreatePaymentLinkDto() {}

	public CreatePaymentLinkDto(Long amount, String orderId, String phoneNumber, String name, String email) {
		super();
		this.amount = amount;
		this.orderId = orderId;
		this.phoneNumber = phoneNumber;
		this.name = name;
		this.email = email;
	};
	
	

}
