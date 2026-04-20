package com.example.employee.auth.token;

import com.example.employee.auth.domain.UserAccount;
import com.nimbusds.jose.jwk.RSAKey;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.stream.Collectors;

@Service
public class TokenService {

    public static final String ISSUER = "auth-service";

    private final JwtEncoder jwtEncoder;
    private final RSAKey rsaKey;

    public TokenService(JwtEncoder jwtEncoder, RSAKey rsaKey) {
        this.jwtEncoder = jwtEncoder;
        this.rsaKey = rsaKey;
    }

    public String createAccessToken(UserAccount user) {
        Instant now = Instant.now();
        Instant exp = now.plus(1, ChronoUnit.HOURS);
        var roleAuthorities = user.getRoles().stream()
                .map(r -> "ROLE_" + r.getName())
                .collect(Collectors.toSet());

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(ISSUER)
                .subject(user.getId().toString())
                .issuedAt(now)
                .expiresAt(exp)
                .claim("email", user.getEmail())
                .claim("roles", roleAuthorities)
                .build();

        var headers = org.springframework.security.oauth2.jwt.JwsHeader.with(() -> "RS256")
                .keyId(rsaKey.getKeyID())
                .build();

        return jwtEncoder.encode(JwtEncoderParameters.from(headers, claims)).getTokenValue();
    }
}
