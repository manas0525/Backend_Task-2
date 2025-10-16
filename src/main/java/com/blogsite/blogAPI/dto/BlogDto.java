package com.blogsite.blogAPI.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BlogDto {

    private Integer blogid;

    @NotBlank(message = "Please provide the title of the blog")
    private String title;

    @NotBlank(message = "Please provide the content of the blog")
    private String content;

    @NotBlank(message = "Please provide the category of the blog")
    private String category;

    private Integer publication_date;

    @NotBlank(message = "Please provide the blog's poster")
    private String poster;

    @NotBlank(message = "Please provide the blog's poster")
    private String posterurl;
}
