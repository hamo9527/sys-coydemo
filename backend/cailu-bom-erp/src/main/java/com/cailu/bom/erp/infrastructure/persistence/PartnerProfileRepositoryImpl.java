package com.cailu.bom.erp.infrastructure.persistence;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cailu.bom.erp.domain.model.PartnerProfile;
import com.cailu.bom.erp.domain.repository.PartnerProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PartnerProfileRepositoryImpl implements PartnerProfileRepository {

    private final ErpSupplierMapper supplierMapper;
    private final ErpCustomerMapper customerMapper;

    @Override
    public List<PartnerProfile> listSuppliers(String keyword) {
        LambdaQueryWrapper<ErpSupplierDO> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            String value = keyword.trim();
            wrapper.and(w -> w.like(ErpSupplierDO::getCode, value)
                    .or().like(ErpSupplierDO::getName, value)
                    .or().like(ErpSupplierDO::getContact, value)
                    .or().like(ErpSupplierDO::getMobile, value));
        }
        return supplierMapper.selectList(wrapper.orderByDesc(ErpSupplierDO::getId))
                .stream().map(this::toProfile).toList();
    }

    @Override
    public Optional<PartnerProfile> findSupplierById(Long id) {
        return Optional.ofNullable(supplierMapper.selectById(id)).map(this::toProfile);
    }

    @Override
    public Optional<PartnerProfile> findSupplierByCode(String code) {
        return Optional.ofNullable(supplierMapper.selectOne(new LambdaQueryWrapper<ErpSupplierDO>()
                .eq(ErpSupplierDO::getCode, code).last("LIMIT 1"))).map(this::toProfile);
    }

    @Override
    public PartnerProfile saveSupplier(PartnerProfile profile) {
        ErpSupplierDO row = new ErpSupplierDO();
        row.setId(profile.id());
        row.setCode(profile.code());
        row.setName(profile.name());
        row.setContact(profile.contact());
        row.setMobile(profile.mobile());
        row.setStatus(profile.status());
        if (row.getId() == null) {
            supplierMapper.insert(row);
        } else {
            supplierMapper.updateById(row);
        }
        return toProfile(row);
    }

    @Override
    public void deleteSupplier(Long id) {
        supplierMapper.deleteById(id);
    }

    @Override
    public List<PartnerProfile> listCustomers(String keyword) {
        LambdaQueryWrapper<ErpCustomerDO> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            String value = keyword.trim();
            wrapper.and(w -> w.like(ErpCustomerDO::getCode, value)
                    .or().like(ErpCustomerDO::getName, value)
                    .or().like(ErpCustomerDO::getContact, value)
                    .or().like(ErpCustomerDO::getMobile, value));
        }
        return customerMapper.selectList(wrapper.orderByDesc(ErpCustomerDO::getId))
                .stream().map(this::toProfile).toList();
    }

    @Override
    public Optional<PartnerProfile> findCustomerById(Long id) {
        return Optional.ofNullable(customerMapper.selectById(id)).map(this::toProfile);
    }

    @Override
    public Optional<PartnerProfile> findCustomerByCode(String code) {
        return Optional.ofNullable(customerMapper.selectOne(new LambdaQueryWrapper<ErpCustomerDO>()
                .eq(ErpCustomerDO::getCode, code).last("LIMIT 1"))).map(this::toProfile);
    }

    @Override
    public PartnerProfile saveCustomer(PartnerProfile profile) {
        ErpCustomerDO row = new ErpCustomerDO();
        row.setId(profile.id());
        row.setCode(profile.code());
        row.setName(profile.name());
        row.setContact(profile.contact());
        row.setMobile(profile.mobile());
        row.setStatus(profile.status());
        if (row.getId() == null) {
            customerMapper.insert(row);
        } else {
            customerMapper.updateById(row);
        }
        return toProfile(row);
    }

    @Override
    public void deleteCustomer(Long id) {
        customerMapper.deleteById(id);
    }

    private PartnerProfile toProfile(ErpSupplierDO row) {
        return new PartnerProfile(row.getId(), row.getCode(), row.getName(),
                row.getContact(), row.getMobile(), row.getStatus());
    }

    private PartnerProfile toProfile(ErpCustomerDO row) {
        return new PartnerProfile(row.getId(), row.getCode(), row.getName(),
                row.getContact(), row.getMobile(), row.getStatus());
    }
}
