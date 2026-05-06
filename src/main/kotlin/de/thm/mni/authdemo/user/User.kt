package de.thm.mni.authdemo.user

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "users")
data class User(
  @Id val id: UUID,
  val email: String,
  @Column(name = "password_hash") val passwordHash: String,
  val roles: List<String> = listOf("USER"),
) {
  constructor(email: String, passwordHash: String) : this(UUID.randomUUID(), email, passwordHash)
}
