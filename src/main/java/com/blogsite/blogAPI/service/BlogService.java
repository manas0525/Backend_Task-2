package com.blogsite.blogAPI.service;

import com.blogsite.blogAPI.dto.BlogDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface BlogService {

    BlogDto addBlog(BlogDto blogdto, MultipartFile File) throws IOException;

    BlogDto getBlog(Integer blogid);

    List<BlogDto> getAllBlogs();
}
