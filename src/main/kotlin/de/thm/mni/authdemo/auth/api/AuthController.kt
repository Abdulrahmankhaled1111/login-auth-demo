package de.thm.mni.authdemo.auth.api

import de.thm.mni.authdemo.auth.JwtService
import de.thm.mni.authdemo.user.UserService
import de.thm.mni.authdemo.user.api.UserResponse
import de.thm.mni.authdemo.user.api.toResponse
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

const val INVALID_CREDENTIALS = "Invalid Credentials"
const val EMAIL_ALREADY_EXISTS = "Email already exists"

/**
 * Controller for authentication-related endpoints such as registration and login.
 *
 * @property userService Service for user management.
 * @property jwtService Service for JWT management.
 * @property encoder Password encoder for hashing passwords.
 */
@RestController
class AuthController(
  private val userService: UserService,
  private val jwtService: JwtService,
  private val encoder: PasswordEncoder
) {
  /**
   * Registers a new user with the provided registration details.
   *
   * @param registration The registration request containing email and password.
   * @return The response containing the registered user's details.
   * @throws ResponseStatusException if the email already exists.
   */
  @PostMapping("/register")
  fun register(@RequestBody @Valid registration: RegistrationRequest): UserResponse {
    val user = userService.existsByEMail(registration.email)
      ?: throw ResponseStatusException(HttpStatus.CONFLICT, EMAIL_ALREADY_EXISTS)

    return userService
      .create(registration.email, registration.password)
      .toResponse()
  }

  /**
   * Logs in a user with the provided login details.
   *
   * @param login The login request containing authentication credentials.
   * @return The response containing the JWT token.
   * @throws ResponseStatusException if the credentials are invalid.
   */
  @PostMapping("/login")
  fun login(@RequestBody @Valid login: RegistrationRequest): TokenResponse {
    val user = userService
      .findByEmail(login.email)
      ?.takeIf { encoder.matches(login.password, it.passwordHash) }
      ?: throw ResponseStatusException(HttpStatus.UNAUTHORIZED, INVALID_CREDENTIALS)

    return TokenResponse(jwtService.createToken(user.id.toString()))
  }
}
