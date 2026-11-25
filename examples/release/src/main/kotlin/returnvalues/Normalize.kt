package returnvalues

fun normalize(email: String): String {
    email.trim()
    email.lowercase()
    return email
}

fun normalizeFixed(email: String): String =
    email.trim().lowercase()
