package de.thm.mni.authdemo.util

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder

/**
 * A PasswordEncoder that adds a pepper to the password before encoding it with BCrypt.
 *
 * @param pepper The secret pepper to be added to the password. Must not be blank.
 */
class SaltPepperPasswordEncoder(val pepper: String) : PasswordEncoder {
  init { require(pepper.isNotBlank()) { "Pepper must not be blank" } }

  private val encoder = BCryptPasswordEncoder()

  private fun extendWithPepper(rawPassword: CharSequence?): String =
    (rawPassword?.toString() ?: "") + pepper

  /**
   * Encodes the raw password with pepper and salt using hash iterations.
   * @param rawPassword The raw password to encode.
   * @return The encoded password.
   */
  override fun encode(rawPassword: CharSequence?): String? =
    encoder.encode(extendWithPepper(rawPassword))

  /**
   * Checks if the raw password matches the encoded password.
   * @param rawPassword The raw password to check.
   * @param encodedPassword The encoded password to compare against.
   * @return True if the passwords match, false otherwise.
   */
  override fun matches(rawPassword: CharSequence?, encodedPassword: String?): Boolean =
    encoder.matches(extendWithPepper(rawPassword), encodedPassword)

  /**
   * Determines if the encoded password needs to be upgraded.
   * @param encodedPassword The encoded password to check.
   * @return True if the encoding needs to be upgraded, false otherwise.
   */
  override fun upgradeEncoding(encodedPassword: String?): Boolean =
    encoder.upgradeEncoding(encodedPassword)
}
