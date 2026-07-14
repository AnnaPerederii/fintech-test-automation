package models.error;

import java.util.List;
import lombok.Data;

@Data
public class Error {
	private String code;
	private String recommendedMessageForUser;
	private List<String> messages;
}