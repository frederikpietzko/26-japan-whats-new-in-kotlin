package constants

annotation class Query(val value: String)

const val FIND_ACTIVE = """
    SELECT * FROM users
    WHERE active = true
""".trimIndent()

interface UserRepository {
    @Query("""
        SELECT u FROM User u
        WHERE u.active = true
    """.trimIndent())
    fun findActive(): List<Any>
}

const val DAY_IN_SECONDS = 60u * 60u * 24u
