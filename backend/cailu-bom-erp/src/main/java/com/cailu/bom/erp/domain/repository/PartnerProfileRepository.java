package com.cailu.bom.erp.domain.repository;

import com.cailu.bom.erp.domain.model.PartnerProfile;

import java.util.List;
import java.util.Optional;

public interface PartnerProfileRepository {

    List<PartnerProfile> listSuppliers(String keyword);

    Optional<PartnerProfile> findSupplierById(Long id);

    Optional<PartnerProfile> findSupplierByCode(String code);

    PartnerProfile saveSupplier(PartnerProfile profile);

    void deleteSupplier(Long id);

    List<PartnerProfile> listCustomers(String keyword);

    Optional<PartnerProfile> findCustomerById(Long id);

    Optional<PartnerProfile> findCustomerByCode(String code);

    PartnerProfile saveCustomer(PartnerProfile profile);

    void deleteCustomer(Long id);
}
