package models.cardpayments.orderstatus.response;

import lombok.Data;

@Data
public class CascadeStepsItem{
	private String mid_descriptor;
	private String route_id;
	private int cascade_number;
	private String mid;
	private String segment_id;
}