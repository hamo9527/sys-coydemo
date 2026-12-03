package com.cailu.bom.erp.domain.model;

public record PartnerProfile(
        Long id,
        String code,
        String name,
        String contact,
        String mobile,
        Integer status
) {
}
