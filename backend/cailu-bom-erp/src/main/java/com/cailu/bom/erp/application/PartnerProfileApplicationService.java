package com.cailu.bom.erp.application;

import java.util.List;

public interface PartnerProfileApplicationService {

    List<PartnerProfileView> listSuppliers(String keyword);

    PartnerProfileView createSupplier(PartnerProfileCommand command);

    PartnerProfileView updateSupplier(Long id, PartnerProfileCommand command);

    void deleteSupplier(Long id);

    List<PartnerProfileView> listCustomers(String keyword);

    PartnerProfileView createCustomer(PartnerProfileCommand command);

    PartnerProfileView updateCustomer(Long id, PartnerProfileCommand command);

    void deleteCustomer(Long id);
}
