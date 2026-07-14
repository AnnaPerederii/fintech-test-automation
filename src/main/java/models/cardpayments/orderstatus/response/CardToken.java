package models.cardpayments.orderstatus.response;

import lombok.Data;

@Data
public class CardToken{
	private String originalPaymentMethod;
	private String token;
}