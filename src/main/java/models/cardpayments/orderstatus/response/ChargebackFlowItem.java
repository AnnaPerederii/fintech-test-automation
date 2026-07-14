package models.cardpayments.orderstatus.response;

import lombok.Data;

@Data
public class ChargebackFlowItem{
	private String date;
	private String deadline_date;
	private int amount;
	private String settlement_date;
	private String arn_code;
	private String currency;
	private int id;
	private String updated_date;
	private int dispute_amount;
	private String type;
	private String status;
}