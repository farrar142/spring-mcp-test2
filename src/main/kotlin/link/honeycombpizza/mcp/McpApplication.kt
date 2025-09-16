package link.honeycombpizza.mcp

import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.tool.ToolCallbackProvider
import org.springframework.ai.tool.method.MethodToolCallbackProvider
import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Bean

@SpringBootApplication
class McpApplication{
	// 서버 구동시 실행되는 함수 추가
	@Bean
	fun run(postRepository: PostRepository) = CommandLineRunner {
		// 샘플 데이터 추가
		val posts = postRepository.count()
		println("현재 $posts 개의 글이 있습니다.")
		if (posts == 0L) {
			for (i in 1..127) {
				postRepository.save(
					Post(
						title = "Sample Post $i",
						content = "This is the content of sample post number $i. It contains some interesting information about various topics."
					)
				)
			}
			val count = postRepository.count()
			println("샘플 데이터 추가 완료! 총 $count 개의 글이 있습니다.")
		}
	}
	// PostService를 MCPtools에 등록하는 Bean 추가
	@Bean
	fun postTools(postService: PostService) :ToolCallbackProvider{
		return MethodToolCallbackProvider
			.builder()
			.toolObjects(postService)
			.build()
	}
}

fun main(args: Array<String>) {
	runApplication<McpApplication>(*args)
}
