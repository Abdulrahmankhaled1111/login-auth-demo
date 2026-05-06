package de.thm.mni.authdemo.auth.api

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank

/**
 * Registration request data transfer object.
 *
 * @property email The email of the user trying to register.
 * @property password The password of the user trying to register.
 */
data class RegistrationRequest(
  @field:Email val email: String,
  @field:NotBlank val password: String,
)
