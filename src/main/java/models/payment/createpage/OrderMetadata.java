package models.payment.createpage;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OrderMetadata {
	private String couponCode;
	private String partnerId;
}