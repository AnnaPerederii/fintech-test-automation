package models.alternativepaymentmethods.orderstatus.response;

import lombok.Data;

@Data
public class BillingAddress{
	private String zip;
	private String country;
	private String city;
	private String state;
	private String line2;
	private String line1;
}