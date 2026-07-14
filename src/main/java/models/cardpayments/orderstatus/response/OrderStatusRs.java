package models.cardpayments.orderstatus.response;

import lombok.Data;

import java.util.Map;

@Data
public class OrderStatusRs {
	private ThreeDs three_ds;
	private OrderMetadata order_metadata;
	private Error error;
	private Map<String, Transaction> transactions;
	private AntifraudResult antifraud_result;
	private Routing routing;
	private Object chargebacks;
	private DeviceInfo device_info;
	private VerificationResult verification_result;
	private String verify_url;
	private Transaction transaction;
	private String redirect_url;
	private Order order;
	@Deprecated
	private Object pay_form;
	@Deprecated
	private Object payment_adviser;
}