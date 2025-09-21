package co.com.crediya.usecase.report;

import co.com.crediya.model.aprovedreport.ApprovedReport;
import co.com.crediya.model.aprovedreport.gateways.ApprovedReportRepository;
import co.com.crediya.model.aprovedreport.solicitud.Solicitud;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.logging.Logger;

@RequiredArgsConstructor
public class ReportUseCase {

    private static final String METRICA_APPROVED_REPORT = "approved-report";
    private static final Logger log = Logger.getLogger(ReportUseCase.class.getName());

    private final ApprovedReportRepository approvedReportRepository;

    public Mono<Void> updateApprovedReport(Solicitud solicitud) {
        log.info("ReportUseCase.updateApprovedReport: Starting updateApprovedReport for solicitud " + solicitud);
        return approvedReportRepository.findById(METRICA_APPROVED_REPORT)
                .doOnNext(r -> log.info("Encontrado en Dynamo: " + r))
                .defaultIfEmpty(ApprovedReport.builder()
                        .metrica(METRICA_APPROVED_REPORT)
                        .quantityApproved(0)
                        .totalAmountApproved(BigDecimal.ZERO)
                        .updateAt(LocalTime.now())
                        .build())
                .flatMap(report -> {
                    report.setQuantityApproved(report.getQuantityApproved() + 1);
                    report.setTotalAmountApproved(report.getTotalAmountApproved().add(solicitud.getMonto()));
                    report.setUpdateAt(LocalTime.now());
                    return approvedReportRepository.save(report);
                }).then();
    }

    public Mono<ApprovedReport> getReportByMetrica() {
        log.info("ReportUseCase.getReportByMetrica: Starting getReportByMetrica for metrica " + METRICA_APPROVED_REPORT);
        return approvedReportRepository.findById(METRICA_APPROVED_REPORT);
    }
}
