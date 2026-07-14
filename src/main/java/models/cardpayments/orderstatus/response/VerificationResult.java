package models.cardpayments.orderstatus.response;

import lombok.Data;

@Data
public class VerificationResult {
	private String cvv_result;
	private String avs_result;
	private Ani ani;
}