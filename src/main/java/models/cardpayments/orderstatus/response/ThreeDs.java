package models.cardpayments.orderstatus.response;

import lombok.Data;

@Data
public class ThreeDs{
	private String exception;
	private String eci;
	private String flow;
}