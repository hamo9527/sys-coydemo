package com.cailu.bom.erp.application;

public record PartnerProfileCommand(
        String code,
        String name,
        String contact,
        String mobile,
        Integer status
) {
    public PartnerProfileCommand {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("档案编码不能为空");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("档案名称不能为空");
        }
        code = code.trim();
        name = name.trim();
        if (status == null || (status != 0 && status != 1)) {
            throw new IllegalArgumentException("状态只能为启用或停用");
        }
    }
}
