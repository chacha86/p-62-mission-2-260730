package com.mysite.sbb.user;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder pwdEncoder;

    public SiteUser create(String username, String password, String email) {
        SiteUser user = new SiteUser(username, pwdEncoder.encode(password), email);
        return userRepository.save(user);
    }
}
