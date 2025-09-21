package co.com.crediya.api;

import co.com.crediya.api.mapper.ApprovedReportMapper;
import co.com.crediya.usecase.report.ReportUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class Handler {

    private final ReportUseCase reportUseCase;
    private final ApprovedReportMapper approvedReportMapper;

    public Mono<ServerResponse> listenGETReportUseCase(ServerRequest serverRequest) {
        return reportUseCase.getReportByMetrica()
                        .map(approvedReportMapper::toResponse)
                        .flatMap(reportDto -> ServerResponse.ok().bodyValue(reportDto));

    }

}
