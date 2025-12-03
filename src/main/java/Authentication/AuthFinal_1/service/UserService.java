package Authentication.AuthFinal_1.service;

import Authentication.AuthFinal_1.model.RegisterRequest;
import Authentication.AuthFinal_1.model.User;
import Authentication.AuthFinal_1.model.JwtResponse;
import Authentication.AuthFinal_1.model.User;
import Authentication.AuthFinal_1.dao.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public JwtResponse register(RegisterRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));


        userRepo.save(user);


        String fakeToken = "dummy-token";

        return new JwtResponse(fakeToken);
    }
}
