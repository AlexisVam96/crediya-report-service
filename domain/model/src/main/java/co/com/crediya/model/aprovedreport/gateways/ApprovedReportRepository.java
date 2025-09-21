package co.com.crediya.model.aprovedreport.gateways;

import co.com.crediya.model.aprovedreport.ApprovedReport;
import reactor.core.publisher.Mono;

public interface ApprovedReportRepository {

    Mono<ApprovedReport> save(ApprovedReport reporte);

    Mono<ApprovedReport> findById(String id);
}
