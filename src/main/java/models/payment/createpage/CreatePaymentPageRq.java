package models.payment.createpage;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreatePaymentPageRq {
	private PageCustomization page_customization;
	private Order order;

	public static CreatePaymentPageRq getDefaultOrder() {
		return CreatePaymentPageRq.builder()
				.page_customization(PageCustomization.getDefaultPageCustomization())
				.order(Order.defaultOrderDetails())
				.build();
	}
}