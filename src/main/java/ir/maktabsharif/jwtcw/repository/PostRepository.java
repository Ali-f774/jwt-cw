package ir.maktabsharif.jwtcw.repository;

import ir.maktabsharif.jwtcw.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post,Long> {

}
