package com.blogsite.blogAPI.service;

import com.blogsite.blogAPI.dto.BlogDto;
import com.blogsite.blogAPI.entities.Blog;
import com.blogsite.blogAPI.repositries.BlogRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class BlogServiceImpl implements BlogService {

    private  final BlogRepository blogRepository;

    private final FileService fileService;

    @Value("${project.poster}")
    private String path;

    @Value("${base.url}")
    private String baseUrl;

    public BlogServiceImpl(BlogRepository blogRepository, FileService fileService) {
        this.blogRepository = blogRepository;
        this.fileService = fileService;
    }

    @Override
    public BlogDto addBlog(BlogDto blogdto, MultipartFile file) throws IOException {
        //Upload the file
        String uploadedFileName = fileService.uploadFile(path, file);

        //set the value of the field poster as filename
        blogdto.setPoster(uploadedFileName);

        //map dto to blog object
        Blog blog = new Blog(
                blogdto.getBlogid(),
                blogdto.getTitle(),
                blogdto.getContent(),
                blogdto.getCategory(),
                blogdto.getPublication_date(),
                blogdto.getPoster()
        );

        //save the blog object -> saved Blog object
        Blog savedblog = blogRepository.save(blog);

        //generate the posterUrl
        String posterUrl = baseUrl + "/file" + uploadedFileName;

        //map blog object to DTO and return it
        BlogDto response = new BlogDto(
                savedblog.getBlogid(),
                savedblog.getTitle(),
                savedblog.getContent(),
                savedblog.getCategory(),
                savedblog.getPublication_date(),
                savedblog.getPoster(),
                posterUrl
        );


        return response;
    }

    @Override
    public BlogDto getBlog(Integer blogid) {
        return null;
    }

    @Override
    public List<BlogDto> getAllBlogs() {
        return List.of();
    }
}
