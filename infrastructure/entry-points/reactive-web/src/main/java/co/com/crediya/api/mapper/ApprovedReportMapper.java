package co.com.crediya.api.mapper;

import co.com.crediya.api.dto.ApprovedReportDto;
import co.com.crediya.model.aprovedreport.ApprovedReport;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ApprovedReportMapper {

    ApprovedReportDto toResponse(ApprovedReport user);
}
