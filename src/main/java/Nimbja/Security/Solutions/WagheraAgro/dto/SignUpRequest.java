package Nimbja.Security.Solutions.WagheraAgro.dto;

import lombok.Data;

@Data
public class SignUpRequest {
    private String fullName;
    private String email;
    private Long mobileNumber;
    private String password;
}
