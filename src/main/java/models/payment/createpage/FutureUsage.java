package models.payment.createpage;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class FutureUsage {
	private String payment_type;
}