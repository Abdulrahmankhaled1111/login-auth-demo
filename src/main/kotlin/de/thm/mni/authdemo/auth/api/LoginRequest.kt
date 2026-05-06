package de.thm.mni.authdemo.auth.api

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank

/**
 * Login request data transfer object.
 *
 * @property email The email of the user trying to log in.
 * @property password The password of the user trying to log in.
 */
data class LoginRequest(
  @field:Email @field:NotBlank val email: String,
  @field:NotBlank val password: String,
)
