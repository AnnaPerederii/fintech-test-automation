package models.cardpayments.orderstatus.response;

import lombok.Data;

@Data
public class BillingDetails{
	private String zip;
	private String country;
	private String address;
	private String city;
	private String state;
}