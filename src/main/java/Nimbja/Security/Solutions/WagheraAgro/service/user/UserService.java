package Nimbja.Security.Solutions.WagheraAgro.service.user;

import Nimbja.Security.Solutions.WagheraAgro.dto.LoginRequest;
import Nimbja.Security.Solutions.WagheraAgro.dto.SignUpRequest;

public interface UserService {
    String registerUser(SignUpRequest request);
    String loginUser(LoginRequest request);
}
