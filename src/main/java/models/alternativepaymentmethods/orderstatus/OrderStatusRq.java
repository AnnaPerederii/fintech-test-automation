package models.alternativepaymentmethods.orderstatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OrderStatusRq {
    private String order_id;
}
