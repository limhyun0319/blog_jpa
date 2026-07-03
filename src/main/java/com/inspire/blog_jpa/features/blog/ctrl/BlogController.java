package com.inspire.blog_jpa.features.blog.ctrl;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inspire.blog_jpa.features.blog.domain.dto.BlogRequestDTO;
import com.inspire.blog_jpa.features.blog.domain.dto.BlogResponseDTO;
import com.inspire.blog_jpa.features.blog.service.BlogService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class BlogController {
    private final BlogService blogService;

    @PostMapping("/blogs")
    public ResponseEntity<?> write(@RequestBody BlogRequestDTO request) {
        System.out.println("debug >>> blog controller write");
        System.out.println("debug >>> params : "+request);

        BlogResponseDTO response = blogService.write(request);
        System.out.println("debug >>> blog controller write response : "+response);

        if (response != null){
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/blogs")
    public ResponseEntity<?> blogs() {
        System.out.println("debug >>> blog controller blogs");

        List<BlogResponseDTO> response = blogService.blogs();
        System.out.println("debug >>> blog controller response : "+response.size());

        if (response.size() != 0){
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } else {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
    }

    @GetMapping("/blogs/{id}")
    public ResponseEntity<?> read(@PathVariable("id") Integer id) {
        System.out.println("debug >>> blog controller read");

        BlogResponseDTO response = blogService.read(id);
        System.out.println("debug >>> blog read response : "+response);

        if (response != null){
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } else {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
    }
    
    
}
