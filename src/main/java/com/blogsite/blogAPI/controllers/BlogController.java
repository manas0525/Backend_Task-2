package com.blogsite.blogAPI.controllers;

import com.blogsite.blogAPI.dto.BlogDto;
import com.blogsite.blogAPI.service.BlogService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/v1/blog")
public class BlogController {

    private final BlogService blogService;

    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    @PostMapping("/add-blog")
    public ResponseEntity<BlogDto> addBlogHandler(@RequestPart MultipartFile file,
                                                  @RequestPart  String blogDto) throws IOException {


        BlogDto dto = convertTOBlogDto(blogDto);
        return new ResponseEntity<>(blogService.addBlog(dto, file), HttpStatus.CREATED);

    }

     private BlogDto convertTOBlogDto(String blogDtoObj) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
         return objectMapper.readValue(blogDtoObj, BlogDto.class);

     }
}
