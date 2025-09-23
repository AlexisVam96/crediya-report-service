package co.com.crediya.usecase.report;

import co.com.crediya.model.aprovedreport.ApprovedReport;
import co.com.crediya.model.aprovedreport.gateways.ApprovedReportRepository;
import co.com.crediya.model.aprovedreport.solicitud.Solicitud;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ReportUseCaseTest {

    private ApprovedReportRepository repository;
    private ReportUseCase useCase;

    @BeforeEach
    void setUp() {
        repository = mock(ApprovedReportRepository.class);
        useCase = new ReportUseCase(repository);
    }

    @Test
    void updateApprovedReport_shouldUpdateExistingReport() {
        ApprovedReport existing = ApprovedReport.builder()
                .metrica("approved-report")
                .quantityApproved(2)
                .totalAmountApproved(new BigDecimal("100.00"))
                .updateAt(LocalTime.now())
                .build();

        Solicitud solicitud = mock(Solicitud.class);
        when(solicitud.getMonto()).thenReturn(new BigDecimal("50.00"));

        when(repository.findById("approved-report")).thenReturn(Mono.just(existing));
        when(repository.save(any(ApprovedReport.class))).thenReturn(Mono.just(existing));

        StepVerifier.create(useCase.updateApprovedReport(solicitud))
                .verifyComplete();

        ArgumentCaptor<ApprovedReport> captor = ArgumentCaptor.forClass(ApprovedReport.class);
        verify(repository).save(captor.capture());
        ApprovedReport saved = captor.getValue();
        assertEquals(3, saved.getQuantityApproved());
        assertEquals(new BigDecimal("150.00"), saved.getTotalAmountApproved());
    }

    @Test
    void updateApprovedReport_shouldCreateNewReportIfNotFound() {
        Solicitud solicitud = mock(Solicitud.class);
        when(solicitud.getMonto()).thenReturn(new BigDecimal("25.00"));

        when(repository.findById("approved-report")).thenReturn(Mono.empty());
        when(repository.save(any(ApprovedReport.class))).thenAnswer(invocation -> Mono.just(invocation.getArgument(0)));

        StepVerifier.create(useCase.updateApprovedReport(solicitud))
                .verifyComplete();

        ArgumentCaptor<ApprovedReport> captor = ArgumentCaptor.forClass(ApprovedReport.class);
        verify(repository).save(captor.capture());
        ApprovedReport saved = captor.getValue();
        assertEquals(1, saved.getQuantityApproved());
        assertEquals(new BigDecimal("25.00"), saved.getTotalAmountApproved());
        assertEquals("approved-report", saved.getMetrica());
    }

    @Test
    void getReportByMetrica_shouldReturnReport() {
        ApprovedReport report = ApprovedReport.builder()
                .metrica("approved-report")
                .quantityApproved(5)
                .totalAmountApproved(new BigDecimal("200.00"))
                .updateAt(LocalTime.now())
                .build();

        when(repository.findById("approved-report")).thenReturn(Mono.just(report));

        StepVerifier.create(useCase.getReportByMetrica())
                .expectNext(report)
                .verifyComplete();
    }
}