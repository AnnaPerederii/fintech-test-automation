package models.alternativepaymentmethods.orderstatus.response;

import lombok.Data;

@Data
public class PayForm {
	private String return_url;
	private String script_url;
}