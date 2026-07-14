package models.alternativepaymentmethods.orderstatus.response;

import lombok.Data;

@Data
public class PaymentTypeData {

	private Object amount;
	private String currency;
	private String expiration_date;
	private String image_url;
	private String number;
	private String type;

}