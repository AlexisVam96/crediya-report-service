package co.com.crediya.dynamodb;

import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.*;

import java.math.BigDecimal;
import java.time.LocalTime;

/* Enhanced DynamoDB annotations are incompatible with Lombok #1932
         https://github.com/aws/aws-sdk-java-v2/issues/1932*/
@DynamoDbBean
public class ApprovedReportEntity {

    private String metrica;
    private Integer quantityApproved;
    private BigDecimal totalAmountApproved;
    private LocalTime updateAt;

    public ApprovedReportEntity() {
    }

    @DynamoDbPartitionKey
    public String getMetrica() {
        return metrica;
    }

    public void setMetrica(String metrica) {
        this.metrica = metrica;
    }

    public Integer getQuantityApproved() {
        return quantityApproved;
    }

    public void setQuantityApproved(Integer quantityApproved) {
        this.quantityApproved = quantityApproved;
    }

    public BigDecimal getTotalAmountApproved() {
        return totalAmountApproved;
    }

    public void setTotalAmountApproved(BigDecimal totalAmountApproved) {
        this.totalAmountApproved = totalAmountApproved;
    }

    public LocalTime getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(LocalTime updateAt) {
        this.updateAt = updateAt;
    }
}
