package com.company.dto;

import java.math.BigDecimal;

public record CartTotalResponse(
        BigDecimal total
) {}