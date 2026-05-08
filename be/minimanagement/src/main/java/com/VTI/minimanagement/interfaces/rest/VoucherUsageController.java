package com.VTI.minimanagement.interfaces.rest;

import com.VTI.minimanagement.application.usecases.voucherusage.GetAllVoucherUsageUsecase;
import com.VTI.minimanagement.application.usecases.voucherusage.UseVoucherUsecase;
import com.VTI.minimanagement.interfaces.dto.request.VoucherUsageRequest;
import com.VTI.minimanagement.interfaces.dto.response.VoucherUsageResponse;
import com.VTI.minimanagement.interfaces.mapper.VoucherUsageWebMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/voucher-usages")
@RequiredArgsConstructor
@CrossOrigin("*")
public class VoucherUsageController {

    private final UseVoucherUsecase useVoucherUsecase;
    private final GetAllVoucherUsageUsecase getAllVoucherUsageUsecase;
    private final VoucherUsageWebMapper webMapper;

    private Map<String, Object> buildResponse(boolean success, String message, Object data) {
        Map<String, Object> body = new HashMap<>();
        body.put("success", success);
        body.put("message", message);
        body.put("data", data);
        return body;
    }

    // POST /voucher-usages — User sử dụng voucher
    @PostMapping
    public ResponseEntity<Map<String, Object>> useVoucher(@Valid @RequestBody VoucherUsageRequest request) {
        try {
            var usage = useVoucherUsecase.execute(request.getUserId(), request.getVoucherId());
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(buildResponse(true, "Voucher used successfully", webMapper.toResponse(usage)));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(buildResponse(false, e.getMessage(), null));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(buildResponse(false, e.getMessage(), null));
        }
    }

    // GET /voucher-usages — Xem lịch sử sử dụng
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll() {
        List<VoucherUsageResponse> responses = getAllVoucherUsageUsecase.execute()
                .stream()
                .map(webMapper::toResponse)
                .toList();
        return ResponseEntity.ok(buildResponse(true, "Get all voucher usages successfully", responses));
    }
}