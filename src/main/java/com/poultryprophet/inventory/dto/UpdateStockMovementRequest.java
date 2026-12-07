package com.poultryprophet.inventory.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

public record UpdateStockMovementRequest(
        @NotNull @DecimalMin(value = "0.001") BigDecimal quantity,
        LocalDate stockDate,
        BigDecimal purchaseUnitCost,
        Boolean freeOfCharge,
        String supplier,
        String notes
) {}
