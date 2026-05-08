package com.VTI.minimanagement.domain.services;

import com.VTI.minimanagement.domain.entity.user;
import com.VTI.minimanagement.domain.repository.IUserReopsitory;

import java.util.List;

public class UserDomainService  {

    private final IUserReopsitory iUserReopsitory;


    public UserDomainService(IUserReopsitory iUserReopsitory){
        this.iUserReopsitory = iUserReopsitory;
    }

    public user create(user user) {
        return iUserReopsitory.save(user);
    }

    public List<user> findAll(){return iUserReopsitory.findAll();}
    //===== Validate Email
    public boolean validateEmail(user user){
        if(iUserReopsitory.existedEmail(user.getEmail()) || isValidEmail( user.getEmail())){
            return false;
        }
        return false;
    }

    public static boolean isValidEmail(String email) {
        if (email == null) {
            return false;
        }

        String e = email.trim();  // bỏ khoảng trắng đầu cuối

        // 1. Không được rỗng và phải có @
        if (e.isEmpty() || !e.contains("@")) {
            return false;
        }

        // 2. Chỉ được có đúng 1 dấu @
        if (e.indexOf("@") != e.lastIndexOf("@")) {
            return false;
        }

        // 3. Tách local part và domain part
        int atIndex = e.indexOf("@");
        String local = e.substring(0, atIndex);      // phần trước @
        String domain = e.substring(atIndex + 1);    // phần sau @

        // 4. Local và Domain không được rỗng
        if (local.isEmpty() || domain.isEmpty()) {
            return false;
        }

        // 5. Domain phải có ít nhất 1 dấu chấm (.)
        if (!domain.contains(".")) {
            return false;
        }

        // 6. Kiểm tra ký tự hợp lệ
        if (!isValidLocalPart(local) || !isValidDomain(domain)) {
            return false;
        }

        // 7. Domain không được bắt đầu hoặc kết thúc bằng dấu chấm
        if (domain.startsWith(".") || domain.endsWith(".")) {
            return false;
        }

        // 8. Local part không được bắt đầu hoặc kết thúc bằng dấu . hoặc +
        if (local.startsWith(".") || local.endsWith(".") ||
                local.startsWith("+") || local.endsWith("+")) {
            return false;
        }

        return true;
    }

    // Kiểm tra phần Local (trước @)
    private static boolean isValidLocalPart(String local) {
        for (char c : local.toCharArray()) {
            if (!isAllowedLocalChar(c)) {
                return false;
            }
        }
        return true;
    }

    // Kiểm tra phần Domain (sau @)
    private static boolean isValidDomain(String domain) {
        for (char c : domain.toCharArray()) {
            if (!isAllowedDomainChar(c)) {
                return false;
            }
        }
        return true;
    }

    // Ký tự cho phép trong Local Part
    private static boolean isAllowedLocalChar(char c) {
        return Character.isLetterOrDigit(c) ||
                c == '.' || c == '_' || c == '-' || c == '+';
    }

    // Ký tự cho phép trong Domain
    private static boolean isAllowedDomainChar(char c) {
        return Character.isLetterOrDigit(c) || c == '.' || c == '-';
    }
}
