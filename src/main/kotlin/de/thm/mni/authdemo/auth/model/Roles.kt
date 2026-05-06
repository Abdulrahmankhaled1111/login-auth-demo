package de.thm.mni.authdemo.auth.model

/**
 * List of allowed user roles in the system.
 * @fixme This should be implemented as an enum, however, custom enums are not supported by Spring Data JPA out of the box, and hence require additional effort to implement.
 */
val ALLOWED_ROLES = listOf<String>("USER", "ADMIN")
