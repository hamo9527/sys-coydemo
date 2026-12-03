package com.cailu.bom.erp.application;

import com.cailu.bom.common.exception.BusinessException;
import com.cailu.bom.erp.domain.model.PartnerProfile;
import com.cailu.bom.erp.domain.repository.PartnerProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PartnerProfileApplicationServiceImpl implements PartnerProfileApplicationService {

    private final PartnerProfileRepository repository;

    @Override
    public List<PartnerProfileView> listSuppliers(String keyword) {
        return repository.listSuppliers(keyword).stream().map(this::toView).toList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PartnerProfileView createSupplier(PartnerProfileCommand command) {
        ensureSupplierCodeAvailable(command.code(), null);
        return toView(repository.saveSupplier(toProfile(null, command)));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PartnerProfileView updateSupplier(Long id, PartnerProfileCommand command) {
        PartnerProfile existing = repository.findSupplierById(id)
                .orElseThrow(() -> new BusinessException("供应商档案不存在", 404));
        ensureSupplierCodeAvailable(command.code(), id);
        return toView(repository.saveSupplier(toProfile(existing.id(), command)));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSupplier(Long id) {
        repository.findSupplierById(id)
                .orElseThrow(() -> new BusinessException("供应商档案不存在", 404));
        repository.deleteSupplier(id);
    }

    @Override
    public List<PartnerProfileView> listCustomers(String keyword) {
        return repository.listCustomers(keyword).stream().map(this::toView).toList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PartnerProfileView createCustomer(PartnerProfileCommand command) {
        ensureCustomerCodeAvailable(command.code(), null);
        return toView(repository.saveCustomer(toProfile(null, command)));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PartnerProfileView updateCustomer(Long id, PartnerProfileCommand command) {
        PartnerProfile existing = repository.findCustomerById(id)
                .orElseThrow(() -> new BusinessException("客户档案不存在", 404));
        ensureCustomerCodeAvailable(command.code(), id);
        return toView(repository.saveCustomer(toProfile(existing.id(), command)));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteCustomer(Long id) {
        repository.findCustomerById(id)
                .orElseThrow(() -> new BusinessException("客户档案不存在", 404));
        repository.deleteCustomer(id);
    }

    private void ensureSupplierCodeAvailable(String code, Long currentId) {
        repository.findSupplierByCode(code).filter(profile -> !profile.id().equals(currentId))
                .ifPresent(profile -> { throw new BusinessException("供应商编码已存在"); });
    }

    private void ensureCustomerCodeAvailable(String code, Long currentId) {
        repository.findCustomerByCode(code).filter(profile -> !profile.id().equals(currentId))
                .ifPresent(profile -> { throw new BusinessException("客户编码已存在"); });
    }

    private PartnerProfile toProfile(Long id, PartnerProfileCommand command) {
        return new PartnerProfile(id, command.code().trim(), command.name().trim(),
                blankToNull(command.contact()), blankToNull(command.mobile()), command.status());
    }

    private String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }

    private PartnerProfileView toView(PartnerProfile profile) {
        return new PartnerProfileView(profile.id(), profile.code(), profile.name(),
                profile.contact(), profile.mobile(), profile.status());
    }
}
