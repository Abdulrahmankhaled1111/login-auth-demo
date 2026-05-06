package de.thm.mni.authdemo.user.api

import de.thm.mni.authdemo.user.User
import java.util.UUID

class UserResponse(
  val id: UUID,
  val email: String,
  val roles: List<String>,
)

fun User.toResponse() = UserResponse(
  id = this.id,
  email = this.email,
  roles = this.roles
)
