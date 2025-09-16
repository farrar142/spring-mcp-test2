package link.honeycombpizza.mcp

import org.springframework.ai.tool.annotation.Tool
import org.springframework.data.domain.PageRequest
import org.springframework.stereotype.Service

@Service
class PostService(
	private val postRepository: PostRepository
) {
	// 아래 메서드를 MCPtools에 등록
	@Tool(description = "Find posts containing the specified keyword in their content.")
	fun findByContentContaining(keyword: String) = postRepository.findByContentContaining(keyword)

	@Tool(description = "Get the total count of posts.")
	//count
	fun count() = postRepository.count()

	//pageable
	@Tool(description = "Find all posts with pagination. Provide page number and size.")
	fun findAll(page:Int, size:Int): List<Post> {
		val pageable = PageRequest.of(page,size)
		return postRepository.findAll(pageable).toList()
	}



}