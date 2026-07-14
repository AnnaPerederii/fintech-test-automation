package models.cardpayments.orderstatus.response;

import lombok.Data;

@Data
public class Card {
	private String card_holder;
	private String country;
	private String number;
	private String bank;
	private int card_exp_year;
	private String bin;
	private CardToken card_token;
	private String card_exp_month;
	private String card_type;
	private boolean is_reloadable;
	private String brand;
	private String card_id;
	private String card_category;
}