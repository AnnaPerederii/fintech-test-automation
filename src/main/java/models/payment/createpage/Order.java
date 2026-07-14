package models.payment.createpage;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;

import com.github.javafaker.Faker;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Order {
	private String order_id;
	private int amount;
	private String currency;
	private FutureUsage future_usage;
	private String order_description;
	private String order_items;
	private String order_date;
	private int order_number;
	private int settle_interval;
	private String authorization_type;
	private boolean force3ds;
	private List<String> google_pay_allowed_auth_methods;
	private String customer_date_of_birth;
	private String customer_email;
	private String customer_first_name;
	private String customer_last_name;
	private String customer_phone;
	private BillingAddress billing_address;
	private DynamicDescriptor dynamic_descriptor;
	private String traffic_source;
	private String transaction_source;
	private String purchase_country;
	private String geo_country;
	private String geo_city;
	private String language;
	private String website;
	private OrderMetadata order_metadata;
	private String success_url;
	private String fail_url;

	public static Order defaultOrderDetails() {
		var datafaker = new Faker();

		return Order.builder()
				.order_id(datafaker.idNumber().valid())
				.amount(new Random().nextInt(1000, 10000))
				.currency("USD")
				.future_usage(FutureUsage.builder()
						.payment_type("one-time")
						.build())
				.order_description("Premium package")
				.order_items("item 1 x 10, item 2 x 30")
				.order_date(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")))
				.order_number(new Random().nextInt(1, 1000))
				.settle_interval(0)
				.authorization_type("final")
				.force3ds(false)
				.google_pay_allowed_auth_methods(List.of("PAN_ONLY"))
				.customer_date_of_birth("1988-11-21")
				.customer_email("example@test.com")
				.customer_first_name("Nikola")
				.customer_last_name("Tesla")
				.customer_phone("+11234567890")
				.billing_address(BillingAddress.builder()
						.country("USA")
						.state("NY")
						.city("New York")
						.zip("10001")
						.address("123 Main St")
						.build())
				.dynamic_descriptor(new DynamicDescriptor("PRODUCTX"))
				.traffic_source("facebook")
				.transaction_source("main_menu")
				.purchase_country("USA")
				.geo_country("USA")
				.geo_city("New Castle")
				.language("pt")
				.website("https://merchant.example")
				.order_metadata(OrderMetadata.builder()
						.couponCode("NY2025")
						.partnerId("123989")
						.build())
//				.success_url("https://merchant.example/success")
//				.fail_url("https://merchant.example/fail")
				.build();
	}
}