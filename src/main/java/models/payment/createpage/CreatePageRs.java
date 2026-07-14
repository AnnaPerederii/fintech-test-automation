package models.payment.createpage;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreatePageRs {
    private String url;
    private String guid;
    private String id;
}
