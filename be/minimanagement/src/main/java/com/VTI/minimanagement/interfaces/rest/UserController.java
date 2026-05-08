package com.VTI.minimanagement.interfaces.rest;


import com.VTI.minimanagement.application.usecases.user.CreateUserUsecase;
import com.VTI.minimanagement.application.usecases.user.GetAllUserUsecase;
import com.VTI.minimanagement.domain.entity.user;
import com.VTI.minimanagement.interfaces.dto.request.UserRequest;
import com.VTI.minimanagement.interfaces.dto.response.UserResponse;
import com.VTI.minimanagement.interfaces.mapper.UserWebmapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@CrossOrigin("*")
public class UserController {
    private final CreateUserUsecase createUserUsecase;
    private final GetAllUserUsecase getAllUserUsecase;
    private final UserWebmapper userResponse;


    @GetMapping
    public ResponseEntity<List<UserResponse>> getAll(){
        return ResponseEntity.ok(getAllUserUsecase.execute()
                .stream()
                .map(userResponse::toResponse)
                .toList()
                );
    }
    @PostMapping
    public ResponseEntity<UserResponse> create(@Valid @RequestBody UserRequest userRequest){
        System.out.println("=== PAYLOAD NHẬN ĐƯỢC ===");
        System.out.println("Fullname: " + userRequest.getFullname());
        System.out.println("Email   : " + userRequest.getEmail());
        System.out.println("Phone   : " + userRequest.getPhone());
        if (userRequest.getFullname() == null || userRequest.getFullname().trim().isEmpty()) {
            throw new IllegalArgumentException("Fullname is required and cannot be empty!");
        }
        var user = createUserUsecase.execute(userRequest.getFullname(),userRequest.getEmail(),userRequest.getPhone());
        return ResponseEntity.status(HttpStatus.CREATED).body(userResponse.toResponse(user));
    }
}
