package com.cailu.bom.erp.application;

public record PartnerProfileView(
        Long id,
        String code,
        String name,
        String contact,
        String mobile,
        Integer status
) {
}
