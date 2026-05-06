package de.thm.mni.authdemo.security

import de.thm.mni.authdemo.auth.JwtService
import jakarta.servlet.http.HttpServletRequest
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.Authentication
import org.springframework.security.core.userdetails.User
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource

const val AUTHORIZATION_HEADER = "Authorization"
const val BEARER_PREFIX = "Bearer "
const val ROLES_CLAIM = "roles"

/**
 * Factory object to create JWT-based Authentication objects from HTTP requests.
 */
object JWTAuthenticationFactory {

  /**
   * Creates an Authentication object from the JWT token in the HTTP request.
   *
   * @param request The HTTP servlet request containing the JWT token in the Authorization header.
   * @param jwtService The service to validate and parse the JWT token.
   * @return An Authentication object if the token is valid, or null if no valid token is found.
   */
  fun create(request: HttpServletRequest, jwtService: JwtService): Authentication? {
    val token = request.getHeader(AUTHORIZATION_HEADER)
      ?.takeIf { it.startsWith(BEARER_PREFIX) } // Turns null if header is missing or doesn't start with "Bearer "
      ?.removePrefix(BEARER_PREFIX)
      ?: return null // No token found, return null to indicate no authentication

    val jwt = jwtService.validate(token) ?: return null
    val roles = jwt.getClaim(ROLES_CLAIM)?.asArray(String::class.java) ?: arrayOf("USER")

    val userDetails = User.builder()
      .username(jwt.subject)
      .password("") // No password needed for JWT, but required, so we set an empty string
      .roles(*roles)
      .build()

    return UsernamePasswordAuthenticationToken(userDetails, null, userDetails.authorities).apply {
      details = WebAuthenticationDetailsSource().buildDetails(request)
    }
  }
}
