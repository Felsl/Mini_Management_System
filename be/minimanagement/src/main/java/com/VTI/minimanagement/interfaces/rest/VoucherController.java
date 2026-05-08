package com.VTI.minimanagement.interfaces.rest;

import com.VTI.minimanagement.application.usecases.voucher.*;
import com.VTI.minimanagement.domain.entity.voucher;
import com.VTI.minimanagement.interfaces.dto.request.VoucherRequest;
import com.VTI.minimanagement.interfaces.dto.response.VoucherResponse;
import com.VTI.minimanagement.interfaces.mapper.VoucherWebMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/vouchers")
@RequiredArgsConstructor
@CrossOrigin("*")
public class VoucherController {

    private final CreateVoucherUsecase createVoucherUsecase;
    private final GetAllVoucherUsecase getAllVoucherUsecase;
    private final SearchVoucherByCodeUsecase searchVoucherByCodeUsecase;
    private final UpdateVoucherUsecase updateVoucherUsecase;
    private final DeleteVoucherUsecase deleteVoucherUsecase;
    private final VoucherWebMapper voucherWebMapper;

    private Map<String, Object> buildResponse(boolean success, String message, Object data) {
        Map<String, Object> body = new HashMap<>();
        body.put("success", success);
        body.put("message", message);
        body.put("data", data);
        return body;
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll() {
        List<voucher> vouchers = getAllVoucherUsecase.execute();
        List<VoucherResponse> responses = vouchers.stream()
                .map(voucherWebMapper::toResponse)
                .toList();

        return ResponseEntity.ok(buildResponse(true, "Get all vouchers successfully", responses));
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@Valid @RequestBody VoucherRequest request) {
        var created = createVoucherUsecase.execute(
                request.getCode(),
                request.getDiscountPercent(),
                request.getQuantity(),
                request.getExpiredDate(),
                request.getStatus()
        );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(buildResponse(true, "Create voucher successfully", voucherWebMapper.toResponse(created)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable Integer id,
                                                      @Valid @RequestBody VoucherRequest request) {
        var updated = updateVoucherUsecase.execute(
                id,
                request.getCode(),
                request.getDiscountPercent(),
                request.getQuantity(),
                request.getExpiredDate(),
                request.getStatus()
        );

        return ResponseEntity.ok(buildResponse(true, "Update voucher successfully", voucherWebMapper.toResponse(updated)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable Integer id) {
        deleteVoucherUsecase.execute(id);
        return ResponseEntity.ok(buildResponse(true, "Delete voucher successfully", null));
    }

    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchByCode(@RequestParam String code) {
        var result = searchVoucherByCodeUsecase.execute(code);
        return ResponseEntity.ok(buildResponse(
                true,
                result.isPresent() ? "Voucher found" : "Voucher not found",
                result.map(voucherWebMapper::toResponse).orElse(null)
        ));
    }
}