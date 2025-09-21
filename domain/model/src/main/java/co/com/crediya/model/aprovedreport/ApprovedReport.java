package co.com.crediya.model.aprovedreport;
import lombok.*;
//import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class ApprovedReport {

    private String metrica;
    private Integer quantityApproved;
    private BigDecimal totalAmountApproved;
    private LocalTime updateAt;
}
