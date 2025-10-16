package com.blogsite.blogAPI.repositries;

import org.springframework.data.jpa.repository.JpaRepository;
import com.blogsite.blogAPI.entities.Blog;

public interface BlogRepository extends JpaRepository<Blog, Integer> {
}
