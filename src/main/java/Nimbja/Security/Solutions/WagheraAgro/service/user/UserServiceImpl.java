package Nimbja.Security.Solutions.WagheraAgro.service.user;

import Nimbja.Security.Solutions.WagheraAgro.dto.LoginRequest;
import Nimbja.Security.Solutions.WagheraAgro.dto.SignUpRequest;
import Nimbja.Security.Solutions.WagheraAgro.modal.User;
import Nimbja.Security.Solutions.WagheraAgro.repo.UserRepository;
import Nimbja.Security.Solutions.WagheraAgro.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import static Nimbja.Security.Solutions.WagheraAgro.modal.Role.CUSTOMER;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public String registerUser(SignUpRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("User not found");
        }

        User user = new User();
        user.setUsername(request.getFullName());
        user.setMobileNumber(request.getMobileNumber());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(CUSTOMER);

        userRepository.save(user);

        return "User registered successfully";
    }

    @Override
    public String loginUser(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return jwtUtil.generateToken(user);
    }
}
