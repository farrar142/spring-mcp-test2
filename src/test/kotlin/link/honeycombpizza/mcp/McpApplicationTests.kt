package link.honeycombpizza.mcp

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class McpApplicationTests {
	@Autowired
	lateinit var postService: PostService
	@Test
	fun testContentContaining() {
		// given
		val keyword = "반갑"

		// when
		val results = postService.findByContentContaining(keyword)

		// then
		for (post in results) {
			assert(post.content.contains(keyword)) { "Post content does not contain the keyword." }
		}
	}

}
