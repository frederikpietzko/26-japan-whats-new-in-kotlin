package entities

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToMany

@Entity
class Book(
    @Id @GeneratedValue var id: Long? = null,
    @ManyToOne var author: Author? = null,
)

@Entity
class Author {
    @Id @GeneratedValue
    var id: Long? = null

    @OneToMany(mappedBy = "author")
    final val books: List<Book>
        field = mutableListOf()

    fun write(book: Book) {
        books += book
    }
}
