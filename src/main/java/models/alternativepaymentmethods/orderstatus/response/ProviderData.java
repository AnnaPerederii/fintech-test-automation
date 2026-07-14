package models.alternativepaymentmethods.orderstatus.response;

import lombok.Data;

@Data
public class ProviderData{
	private Merchant merchant;
	private BillingAddress billingAddress;
	private ShippingAddress shippingAddress;
	private Payer payer;
}