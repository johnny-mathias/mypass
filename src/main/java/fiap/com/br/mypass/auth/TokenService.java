package fiap.com.br.mypass.auth;

import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;

@Service
public class TokenService {
    private final JwtEncoder jwtEncoder;

    public TokenService(JwtEncoder jwtEncoder) {
        this.jwtEncoder = jwtEncoder;
    }

    public String generateToken(String username) {
        var now = java.time.Instant.now();

        var claims = JwtClaimsSet.builder()
                .subject(username)
                .issuedAt(now)
                .expiresAt(now.plus(10, ChronoUnit.MINUTES))
                .claim("role", "ADMIN")
                .build();
        org.springframework.security.oauth2.jwt.JwtEncoderParameters params = org.springframework.security.oauth2.jwt.JwtEncoderParameters.from(claims);
        return jwtEncoder.encode(params).getTokenValue();
    }
}
