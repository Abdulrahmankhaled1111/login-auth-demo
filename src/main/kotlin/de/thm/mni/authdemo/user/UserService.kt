package de.thm.mni.authdemo.user

import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import java.util.UUID
import kotlin.jvm.optionals.getOrNull

@Service
class UserService(
  private val userRepo: UserRepository,
  private val encoder: PasswordEncoder
) {
  fun existsByEMail(email: String): Boolean = userRepo.existsByEmail(email)

  fun findByEmail(email: String): User? = userRepo.findByEmail(email)

  fun findAll(): Iterable<User> = userRepo.findAll()

  fun findById(id: UUID): User? = userRepo.findById(id).getOrNull()

  fun create(email: String, password: String): User {
    val user = User(
      email = email,
      passwordHash = encoder.encode(password)!!,
    )

    return userRepo.save(user)
  }

  fun save(user: User): User = userRepo.save(user)
}
