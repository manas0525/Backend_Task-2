package com.blogsite.blogAPI.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class Blog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer blogid;

    @Column(nullable = false)
    @NotBlank(message = "Please provide the title of the blog")
    private String title;

    @Column(nullable = false)
    @NotBlank(message = "Please provide the content of the blog")
    private String content;

    @Column(nullable = false)
    @NotBlank(message = "Please provide the category of the blog")
    private String category;

    @Column(nullable = false)
    private Integer publication_date;

    @Column(nullable = false)
    @NotBlank(message = "Please provide the category of the blog")
    private String poster;

}


