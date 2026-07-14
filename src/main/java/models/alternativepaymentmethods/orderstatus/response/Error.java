package models.alternativepaymentmethods.orderstatus.response;

import java.util.List;
import lombok.Data;

@Data
public class Error {

	private String code;
	private List<String> messages;
	private String recommended_message_for_user;

}