package de.thm.mni.authdemo.security

import de.thm.mni.authdemo.auth.JwtService
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

/**
 * Filter that processes JWT authentication for incoming HTTP requests.
 */
@Component
class JwtAuthFilter(private val jwtService: JwtService) : OncePerRequestFilter() {

  /**
   * Filters incoming requests to authenticate using JWT tokens.
   *
   * @param req The HTTP servlet request.
   * @param res The HTTP servlet response.
   * @param filterChain The filter chain to pass the request and response to the next filter.
   */
  override fun doFilterInternal(req: HttpServletRequest, res: HttpServletResponse, filterChain: FilterChain) {
    JWTAuthenticationFactory.create(req, jwtService)?.let {
      SecurityContextHolder.getContext().authentication = it
    }

    filterChain.doFilter(req, res)
  }
}
