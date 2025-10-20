package com.java.loan.config;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.authority.mapping.GrantedAuthoritiesMapper;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientProvider;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientProviderBuilder;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.web.DefaultOAuth2AuthorizedClientManager;
import org.springframework.security.oauth2.client.web.OAuth2AuthorizedClientRepository;
import org.springframework.security.oauth2.core.user.OAuth2UserAuthority;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtDecoders;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import static org.springframework.security.config.Customizer.withDefaults;

@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
@Configuration
public class WebSecurityConfiguration {

        @Value("${application.auth-server}")
        private String authServer;

        @Value("${application.base-url}")
        private String baseUrl;

        @Value("${allowed-origins}")
        private List<String> allowedOrigins;

        @Bean
        SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
                http
                                .authorizeHttpRequests(authorizeRequests -> authorizeRequests
                                                .anyRequest().permitAll())
                                .oauth2ResourceServer(oauth2 -> oauth2
                                                .jwt(jwt -> jwt
                                                                .decoder(jwtDecoder())))
                                .oauth2Client(withDefaults())
                                .oauth2Login(oauth2 -> oauth2
                                                .loginPage("/oauth2/authorization/client-server-oidc")
                                                .userInfoEndpoint(userInfo -> userInfo
                                                                .userAuthoritiesMapper(
                                                                                userAuthoritiesMapper()))
                                                .defaultSuccessUrl("/login/success", true))
                                .csrf(csrf -> csrf.disable())
                                .cors(cors -> cors
                                                .configurationSource(request -> {
                                                        var corsConfig = new org.springframework.web.cors.CorsConfiguration();
                                                        corsConfig.setAllowedOrigins(allowedOrigins);
                                                        corsConfig.setAllowedMethods(List.of("GET", "POST", "PUT",
                                                                        "DELETE", "OPTIONS"));
                                                        corsConfig.setAllowedHeaders(List.of("*"));
                                                        corsConfig.setAllowCredentials(true);
                                                        return corsConfig;
                                                }))
                                .logout(logout -> logout
                                                .logoutRequestMatcher(new AntPathRequestMatcher("/logout", "GET"))
                                                .invalidateHttpSession(true)
                                                .clearAuthentication(true)
                                                .logoutSuccessHandler(logoutSuccessHandler()));
                return http.build();
        }

        @Bean
        LogoutSuccessHandler logoutSuccessHandler() {
                return (request, response, authentication) -> {
                        String logoutUrl = authServer + "/logout?post_logout_redirect_uri=" + baseUrl;
                        response.sendRedirect(logoutUrl);
                };
        }

        @SuppressWarnings("unchecked")
        @Bean
        GrantedAuthoritiesMapper userAuthoritiesMapper() {
                return authorities -> {
                        Set<GrantedAuthority> mappedAuthorities = new HashSet<>(authorities);
                        if (authorities != null) {
                                authorities.forEach(authority -> {
                                        if (authority instanceof OAuth2UserAuthority oauth2Auth) {
                                                String role = (String) oauth2Auth.getAttributes().getOrDefault("role",
                                                                "");
                                                List<String> authoritiesList = (List<String>) oauth2Auth.getAttributes()
                                                                .getOrDefault("authorities", List.of());
                                                authoritiesList.forEach(a -> mappedAuthorities
                                                                .add(new SimpleGrantedAuthority(a)));
                                                mappedAuthorities.add(new SimpleGrantedAuthority(role));
                                        }
                                });
                        }

                        return mappedAuthorities;
                };
        }

        @Bean
        OAuth2AuthorizedClientManager authorizedClientManager(
                        ClientRegistrationRepository clientRegistrationRepository,
                        OAuth2AuthorizedClientRepository authorizedClientRepository) {

                OAuth2AuthorizedClientProvider authorizedClientProvider = OAuth2AuthorizedClientProviderBuilder
                                .builder()
                                .authorizationCode()
                                .refreshToken()
                                .build();
                DefaultOAuth2AuthorizedClientManager authorizedClientManager = new DefaultOAuth2AuthorizedClientManager(
                                clientRegistrationRepository, authorizedClientRepository);
                authorizedClientManager.setAuthorizedClientProvider(authorizedClientProvider);

                return authorizedClientManager;
        }

        @Bean
        PasswordEncoder passwordEncoder() {
                return PasswordEncoderFactories.createDelegatingPasswordEncoder();
        }

        @Bean
        JwtDecoder jwtDecoder() {
                return JwtDecoders.fromIssuerLocation(authServer);
        }

        @Bean
        JwtAuthenticationConverter jwtAuthenticationConverter() {
                JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
                converter.setJwtGrantedAuthoritiesConverter(jwt -> {
                        Set<GrantedAuthority> authorities = new HashSet<>();
                        List<String> authorityList = jwt.getClaimAsStringList("authorities");
                        if (authorityList != null) {
                                authorityList.forEach(
                                                authority -> authorities.add(new SimpleGrantedAuthority(authority)));
                        }
                        String role = jwt.getClaimAsString("role");
                        if (role != null && !role.isEmpty()) {
                                authorities.add(new SimpleGrantedAuthority(role));
                        }
                        return authorities;
                });
                return converter;
        }

}
