package annotations

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class SignUpBefore(
    @field:NotBlank val email: String,
    @field:Size(min = 12) val password: String,
)

data class SignUp(
    @NotBlank val email: String,
    @Size(min = 12) val password: String,
)

data class SignUpAll(
    @all:NotBlank val email: String,
    @all:Size(min = 12) val password: String,
)
