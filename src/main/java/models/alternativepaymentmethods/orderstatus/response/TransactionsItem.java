package models.alternativepaymentmethods.orderstatus.response;

import lombok.Data;

@Data
public class TransactionsItem {

	private String method;
	private String id;
	private String created_at;
	private int amount;
	private String currency;
	private String status;
	private String type;
	private String refund_reason;
	private String refund_reason_code;

}