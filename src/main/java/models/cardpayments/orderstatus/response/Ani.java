package models.cardpayments.orderstatus.response;

import lombok.Data;

@Data
public class Ani {
	private String status;
	private String full_name_match;
	private String first_name_match;
	private String last_name_match;
}