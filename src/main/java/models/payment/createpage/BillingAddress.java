package models.payment.createpage;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BillingAddress {
	private String zip;
	private String country;
	private String address;
	private String city;
	private String state;
}