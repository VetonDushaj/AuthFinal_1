package Authentication.AuthFinal_1.controller;

import Authentication.AuthFinal_1.model.JwtResponse;
import Authentication.AuthFinal_1.model.LoginRequest;
import Authentication.AuthFinal_1.model.RegisterRequest;
import Authentication.AuthFinal_1.service.JwtService;
import Authentication.AuthFinal_1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService service;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public ResponseEntity<JwtResponse> register(@RequestBody RegisterRequest request) {
        JwtResponse token = service.register(request);
        return ResponseEntity.ok(token);
    }

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody LoginRequest request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );


            // Nëse autentikimi është i suksesshëm
            String token = jwtService.generateToken(request.getUsername());
            JwtResponse response = new JwtResponse(token);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            // Nëse autentikimi dështon
            return ResponseEntity.status(401).body(new JwtResponse("Login Failed"));
        }
    }
}
