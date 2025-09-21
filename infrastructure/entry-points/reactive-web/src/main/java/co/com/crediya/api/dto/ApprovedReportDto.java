package co.com.crediya.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
public class ApprovedReportDto {

    private String metrica;
    private Integer quantityApproved;
    private BigDecimal totalAmountApproved;
    private LocalTime updateAt;

}
