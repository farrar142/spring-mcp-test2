package link.honeycombpizza.mcp

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id

@Entity
class Post(
	val title: String,
	val content: String,
	@Id
	@GeneratedValue(
		strategy = GenerationType.AUTO
	)
	val id: Long = 0L
)