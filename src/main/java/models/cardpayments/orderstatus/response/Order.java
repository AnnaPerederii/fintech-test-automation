package models.cardpayments.orderstatus.response;

import lombok.Data;

@Data
public class Order {
	private String processing_currency;
	private String order_description;
	private String mid;
	private String descriptor;
	private String subscription_id;
	private String psp_order_id;
	private String provider_payment_id;
	private int marketing_amount;
	private String product_id;
	private int authorized_amount;
	private String currency;
	private String payment_method;
	private int amount;
	private String marketing_currency;
	private String ip_address;
	private String product_name;
	private String traffic_source;
	private int refunded_amount;
	private String auth_code;
	private String payment_type;
	private int processing_amount;
	private String customer_email;
	private String customer_account_id;
	private String order_id;
	private String status;
	@Deprecated
	private String fraudulent;
}