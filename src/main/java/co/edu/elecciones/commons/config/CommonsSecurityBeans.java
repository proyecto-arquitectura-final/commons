package co.edu.elecciones.commons.config;
import co.edu.elecciones.commons.security.*; import org.springframework.boot.context.properties.EnableConfigurationProperties; import org.springframework.context.annotation.*; import org.springframework.security.core.userdetails.UserDetailsService;
@Configuration @EnableConfigurationProperties(JwtProperties.class)
public class CommonsSecurityBeans { @Bean JwtService jwtService(JwtProperties p){return new JwtService(p);} @Bean JwtAuthenticationFilter jwtAuthenticationFilter(JwtService s, UserDetailsService uds){ return new JwtAuthenticationFilter(s, uds);} }
