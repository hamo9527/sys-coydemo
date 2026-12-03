package com.cailu.bom.erp.interfaces;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PartnerProfileRequest(
        @NotBlank String code,
        @NotBlank String name,
        String contact,
        String mobile,
        @NotNull Integer status
) {
}
