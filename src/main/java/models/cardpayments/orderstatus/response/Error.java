package models.cardpayments.orderstatus.response;

import java.util.List;
import lombok.Data;

@Data
public class Error{
	private String code;
	private String recommendedMessageForUser;
	private List<String> messages;
	private String merchantAdviceCode;
}