package de.thm.mni.authdemo.user.api

import de.thm.mni.authdemo.auth.model.ALLOWED_ROLES
import de.thm.mni.authdemo.user.User
import jakarta.validation.constraints.Email

data class UserUpdateRequest(
  @field:Email val email: String?,
  val roles: List<String>?,
) {
  init {
    if (roles != null && !ALLOWED_ROLES.containsAll(roles)) {
      throw IllegalArgumentException("Only the following roles are allowed: $ALLOWED_ROLES")
    }
  }
  fun toUser(user: User): User = User(
    id = user.id,
    email = this.email ?: user.email,
    passwordHash = user.passwordHash,
    roles = this.roles ?: user.roles,
  )
}
