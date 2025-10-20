package com.java.loan.mapper;

import com.java.loan.dto.loan.CollateralReLoanDTO;
import com.java.loan.model.CollateralReLoan;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CollateralReLoanMapper {

    CollateralReLoanDTO toDTO(CollateralReLoan entity);

    CollateralReLoan toEntity(CollateralReLoanDTO dto);
}
