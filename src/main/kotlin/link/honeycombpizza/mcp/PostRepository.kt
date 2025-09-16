package link.honeycombpizza.mcp

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.repository.CrudRepository


interface PostRepository :CrudRepository<Post,Long>{
	// content를 like검색하는 쿼리 메서드
	fun findByContentContaining(keyword: String): List<Post>
	fun findAll(pageable:Pageable):Page<Post>

}