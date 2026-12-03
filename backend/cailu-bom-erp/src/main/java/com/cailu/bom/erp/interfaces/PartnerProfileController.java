package com.cailu.bom.erp.interfaces;

import com.cailu.bom.common.api.ApiResponse;
import com.cailu.bom.erp.application.PartnerProfileApplicationService;
import com.cailu.bom.erp.application.PartnerProfileCommand;
import com.cailu.bom.erp.application.PartnerProfileView;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/erp")
@RequiredArgsConstructor
public class PartnerProfileController {

    private final PartnerProfileApplicationService service;

    @GetMapping("/suppliers")
    public ResponseEntity<ApiResponse<List<PartnerProfileView>>> listSuppliers(
            @RequestParam(required = false) String keyword) {
        return ResponseEntity.ok(ApiResponse.success(service.listSuppliers(keyword)));
    }

    @PostMapping("/suppliers")
    public ResponseEntity<ApiResponse<PartnerProfileView>> createSupplier(
            @Valid @RequestBody PartnerProfileRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.createSupplier(toCommand(request))));
    }

    @PutMapping("/suppliers/{id}")
    public ResponseEntity<ApiResponse<PartnerProfileView>> updateSupplier(
            @PathVariable Long id, @Valid @RequestBody PartnerProfileRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.updateSupplier(id, toCommand(request))));
    }

    @DeleteMapping("/suppliers/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteSupplier(@PathVariable Long id) {
        service.deleteSupplier(id);
        return ResponseEntity.ok(ApiResponse.<Void>success(null));
    }

    @GetMapping("/customers")
    public ResponseEntity<ApiResponse<List<PartnerProfileView>>> listCustomers(
            @RequestParam(required = false) String keyword) {
        return ResponseEntity.ok(ApiResponse.success(service.listCustomers(keyword)));
    }

    @PostMapping("/customers")
    public ResponseEntity<ApiResponse<PartnerProfileView>> createCustomer(
            @Valid @RequestBody PartnerProfileRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.createCustomer(toCommand(request))));
    }

    @PutMapping("/customers/{id}")
    public ResponseEntity<ApiResponse<PartnerProfileView>> updateCustomer(
            @PathVariable Long id, @Valid @RequestBody PartnerProfileRequest request) {
        return ResponseEntity.ok(ApiResponse.success(service.updateCustomer(id, toCommand(request))));
    }

    @DeleteMapping("/customers/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCustomer(@PathVariable Long id) {
        service.deleteCustomer(id);
        return ResponseEntity.ok(ApiResponse.<Void>success(null));
    }

    private PartnerProfileCommand toCommand(PartnerProfileRequest request) {
        return new PartnerProfileCommand(request.code(), request.name(), request.contact(),
                request.mobile(), request.status());
    }
}
