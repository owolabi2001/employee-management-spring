package com.example.employee.auth.config;

import com.example.employee.auth.crypto.PemRsaKeys;
import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;

import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

@Configuration
public class JwtConfig {

    @Bean
    public RSAKey rsaKey(
            @Value("classpath:keys/dev-private.pem") Resource privateKey,
            @Value("classpath:keys/dev-public.pem") Resource publicKey
    ) throws Exception {
        RSAPrivateKey priv = PemRsaKeys.readPrivatePkcs8(privateKey);
        RSAPublicKey pub = PemRsaKeys.readPublicPkcs8(publicKey);
        return new RSAKey.Builder(pub)
                .privateKey(priv)
                .keyID("employee-platform-dev-1")
                .build();
    }

    @Bean
    public JwtEncoder jwtEncoder(RSAKey rsaKey) {
        JWKSource<SecurityContext> jwkSource = new ImmutableJWKSet<>(new JWKSet(rsaKey));
        return new NimbusJwtEncoder(jwkSource);
    }

}
