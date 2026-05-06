package de.thm.mni.authdemo.user.api

import de.thm.mni.authdemo.user.UserService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

/**
 * Controller for user-related API endpoints.
 *
 * @property userService The service for managing users.
 */
@RestController
@RequestMapping("/api/users")
class UserController(private val userService: UserService) {

  /**
   * Retrieves all users.
   *
   * @return A list of user responses.
   */
  @GetMapping
  fun getAll(): Iterable<UserResponse> =
    userService.findAll().map { it.toResponse() }

  /**
   * Retrieves a user by their ID.
   * @param id The UUID of the user to retrieve.
   * @return The user response if found, null otherwise.
   */
  @GetMapping("/{id}")
  fun getById(@PathVariable id: UUID): UserResponse? =
    userService.findById(id)?.toResponse()

  /**
   * Updates a user's information.
   *
   * @param id The UUID of the user to update.
   * @param userUpdate The request body containing updated user information.
   * @return The updated user response if the user exists, null otherwise.
   */
  @PutMapping("/{id}")
  fun update(@PathVariable id: UUID, @RequestBody userUpdate: UserUpdateRequest): UserResponse? {
    val user = userService.findById(id) ?: return null
    return userService.save(userUpdate.toUser(user)).toResponse()
  }
}
