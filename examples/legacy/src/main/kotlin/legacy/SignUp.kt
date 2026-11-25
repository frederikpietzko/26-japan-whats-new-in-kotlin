package legacy

import jakarta.validation.constraints.NotBlank

data class SignUp(
    @NotBlank val email: String,
)
