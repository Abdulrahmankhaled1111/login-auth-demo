package de.thm.mni.authdemo.secure

import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

/**
 * Controller for secure paths.
 * Just for demonstration purposes.
 */
@RestController
@RequestMapping("/secure")
class SecurePaths {

  /**
   * A secure path for users.
   */
  @GetMapping("/user")
  @PreAuthorize("hasRole('USER')")
  fun userPath(): String = "This is a secure path for users."

  /**
   * A secure path for admins.
   */
  @GetMapping("/admin")
  @PreAuthorize("hasRole('ADMIN')")
  fun adminPath(): String = "This is a secure path for admins."
}
