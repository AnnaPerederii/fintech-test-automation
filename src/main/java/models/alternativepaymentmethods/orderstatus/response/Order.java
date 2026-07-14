package models.alternativepaymentmethods.orderstatus.response;

import lombok.Data;

@Data
public class Order {

	private String method;
	private String order_id;
	private String subscription_id;
	private String token;
	private String created_at;
	private String updated_at;
	private int amount;
	private String currency;
	private String status;
	private String order_description;
	private String descriptor;
	private String customer_account_id;
	private String customer_email;
	private String ip_address;
	private ProviderData provider_data;

}