package com.java.loan.controller;

import com.java.loan.model.client.enums.ClientCivilStatus;
import com.java.loan.model.enums.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/enums")
public class EnumController {
    @GetMapping("/civil-status")
    public ClientCivilStatus[] getClientCivilStatus() {
        return ClientCivilStatus.values();
    }

    @GetMapping("/address-ownerships")
    public AddressOwnership[] getAddressOwnerships() {
        return AddressOwnership.values();
    }

    @GetMapping("/address-types")
    public AddressType[] getAddressTypes() {
        return AddressType.values();
    }

    @GetMapping("/collateral-types")
    public CollateralType[] getCollateralTypes() {
        return CollateralType.values();
    }

    @GetMapping("/property-types")
    public PropertyType[] getPropertyTypes() {
        return PropertyType.values();
    }

    @GetMapping("/employment-types")
    public EmploymentType[] getEmploymentType() {
        return EmploymentType.values();
    }

    @GetMapping("/credit-status")
    public CreditHistoryStatus[] getCreditHistoryStatus() {
        return CreditHistoryStatus.values();
    }
}
