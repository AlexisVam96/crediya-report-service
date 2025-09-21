package co.com.crediya.model.aprovedreport.solicitud;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Solicitud {

    private Integer idSolicitud;
    private BigDecimal monto;
    private Integer plazo;
    private String email;
    private Integer idEstado;
    private Integer idTipoPrestamo;
    private String documentNumber;

    private String nameUser;
    private BigDecimal baseSalary;
    private BigDecimal interestRate;
}
