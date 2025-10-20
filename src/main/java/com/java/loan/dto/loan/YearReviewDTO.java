package com.java.loan.dto.loan;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class YearReviewDTO {

    private String month;
    private Double year1;
    private Double year2;
    private Double year3;
}
