package models.payment.createpage;

import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PageCustomization {
	private String public_name;
	private String order_title;
	private String order_description;
	private List<String> payment_methods;
	private String button_font_color;
	private String button_color;
	private String font_name;
	private boolean is_cardholder_visible;
	private String terms_url;
	private String back_url;



	public static PageCustomization getDefaultPageCustomization() {
		return PageCustomization.builder()
				.public_name("Public Name")
				.order_title("Order Title")
				.order_description("Premium package")
				.payment_methods(List.of("paypal"))
				.button_font_color("#FFFFFF")
				.button_color("#00816A")
				.font_name("Open Sans")
				.is_cardholder_visible(true)
				.terms_url("https://merchant.example/terms")
				.back_url("https://merchant.example/back")
				.build();
	}
}