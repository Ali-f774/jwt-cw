package ir.maktabsharif.jwtcw.config;

import ir.maktabsharif.jwtcw.model.User;
import ir.maktabsharif.jwtcw.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository repository;
    private final PasswordEncoder encoder;

    @Override
    public void run(String... args) throws Exception {
        repository.save(User.builder().username("admin").password(encoder.encode("admin")).role("ADMIN").build());
    }
}
