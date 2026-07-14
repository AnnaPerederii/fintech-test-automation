package models.alternativepaymentmethods.orderstatus.response;

import java.util.List;
import lombok.Data;

@Data
public class OrderStatusRs {

	private Order order;
	private Error error;
	private List<TransactionsItem> transactions;
	private PayForm pay_form;
	private PaymentTypeData payment_type_data;
	private OrderMetadata order_metadata;

}