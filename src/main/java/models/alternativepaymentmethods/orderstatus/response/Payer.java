package models.alternativepaymentmethods.orderstatus.response;

import lombok.Data;

@Data
public class Payer{
	private String accountId;
	private String phone;
	private String lastName;
	private String firstName;
	private String email;
}