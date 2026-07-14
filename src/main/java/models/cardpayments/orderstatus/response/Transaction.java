package models.cardpayments.orderstatus.response;

import lombok.Data;

@Data
public class Transaction {
	private String refund_reason_code;
	private int amount;
	private BillingDetails billing_details;
	private String created_at;
	private String marketing_currency;
	private String descriptor;
	private String scheme_transaction_id;
	private Error error;
	private String authorization_type;
	private String payment_account_reference;
	private String updated_at;
	private String rrn_code;
	private int marketing_amount;
	private CardToken card_token;
	private String arn_code;
	private String currency;
	private String refund_reason;
	private String id;
	private String transaction_link_id;
	private String operation;
	private Card card;
	private String status;
}