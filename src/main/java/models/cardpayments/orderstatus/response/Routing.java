package models.cardpayments.orderstatus.response;

import java.util.List;
import lombok.Data;

@Data
public class Routing{
	private List<CascadeStepsItem> cascade_steps;
}