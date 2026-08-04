package com.healthcare.billing.controller;

import com.healthcare.common.dto.ApiResponse;
import com.healthcare.billing.service.BillingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController @RequestMapping("/api/v1/billing") @RequiredArgsConstructor
public class BillingController {
    private final BillingService service;

    @PostMapping("/payments") @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<BillingService.PaymentResponse> initiate(@RequestBody BillingService.PaymentRequest req) {
        return ApiResponse.success(service.initiate(req));
    }
    @PostMapping("/payments/{id}/confirm")
    public ApiResponse<BillingService.PaymentResponse> confirm(@PathVariable UUID id, @RequestParam String txnId, @RequestParam String signature) {
        return ApiResponse.success(service.confirm(id, txnId, signature));
    }
    @GetMapping("/payments/{id}") public ApiResponse<BillingService.PaymentResponse> get(@PathVariable UUID id) {
        return ApiResponse.success(service.get(id));
    }
}
