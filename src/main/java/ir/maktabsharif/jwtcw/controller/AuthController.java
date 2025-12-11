package ir.maktabsharif.jwtcw.controller;

import ir.maktabsharif.jwtcw.dto.RegisterDto;
import ir.maktabsharif.jwtcw.model.User;
import ir.maktabsharif.jwtcw.repository.UserRepository;
import ir.maktabsharif.jwtcw.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final AuthenticationManager manager;
    private final UserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterDto registerDto){
        if (userRepository.findByUsername(registerDto.getUsername()).isPresent())
            return ResponseEntity.status(400).body("This Username Already In System");
        User author = User.builder().username(registerDto.getUsername())
                .password(encoder.encode(registerDto.getPassword()))
                .role("AUTHOR").build();
        userRepository.save(author);
        return ResponseEntity.ok("Successfully Registered");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody RegisterDto registerDto){
        Optional<User> userOpt = userRepository.findByUsername(registerDto.getUsername());
        if (userOpt.isEmpty())
            return ResponseEntity.status(404).body("Invalid Username For Login");
        User user = userOpt.get();
        if (!encoder.matches(registerDto.getPassword(), user.getPassword()))
            return ResponseEntity.status(403).body("Incorrect Password");
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                registerDto.getUsername(),registerDto.getPassword()
        );
        manager.authenticate(authentication);
        UserDetails userDetails = userDetailsService.loadUserByUsername(registerDto.getUsername());
        String token = jwtUtil.generateToken(userDetails.getUsername());

        return ResponseEntity.ok(token);
    }

    @GetMapping("/author")
    @PreAuthorize("hasRole('AUTHOR')")
    public ResponseEntity<?> author(){
        return ResponseEntity.ok("Welcome Author");
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> admin() {
        return ResponseEntity.ok("Welcome Admin");
    }
}
