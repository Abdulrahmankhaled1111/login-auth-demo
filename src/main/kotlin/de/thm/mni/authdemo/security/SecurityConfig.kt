package de.thm.mni.authdemo.security

import de.thm.mni.authdemo.util.SaltPepperPasswordEncoder
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter

/**
 * Security configuration for the application, setting up password encoding and HTTP security.
 *
 * @property pepper The secret pepper value used in password encoding.
 */
@Configuration
@EnableWebSecurity
class SecurityConfig(@Value("\${app.secret}") private val pepper: String) {

  /**
   * Configures the password encoder bean using a salt and pepper strategy.
   *
   * @return The configured PasswordEncoder instance.
   */
  @Bean
  fun passwordEncoder(): PasswordEncoder = SaltPepperPasswordEncoder(pepper)

  /**
   * Configures the security filter chain for HTTP requests.
   *
   * @param http The HttpSecurity object to configure.
   * @param authFilter The JWT authentication filter to add to the security chain.
   * @return The configured SecurityFilterChain instance.
   */
  @Bean
  fun securityFilterChain(http: HttpSecurity, authFilter: JwtAuthFilter): SecurityFilterChain = http
    .csrf { it.disable() } // Explicitly disable CSRF protection for stateless APIs
    .sessionManagement { it.sessionCreationPolicy(SessionCreationPolicy.STATELESS) }
    .authorizeHttpRequests {
      it.requestMatchers("/register", "/login").permitAll() // Allow public access
      it.anyRequest().authenticated() // Protect all other endpoints
    }
    .addFilterBefore(authFilter, UsernamePasswordAuthenticationFilter::class.java)
    .build()
}
