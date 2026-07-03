package com.inspire.blog_jpa.features.comment.service;

import com.inspire.blog_jpa.features.user.repository.UserRepository;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.inspire.blog_jpa.features.blog.domain.entity.BlogEntity;
import com.inspire.blog_jpa.features.blog.repository.BlogRepository;
import com.inspire.blog_jpa.features.comment.domain.dto.CommentRequestDTO;
import com.inspire.blog_jpa.features.comment.domain.dto.CommentResponseDTO;
import com.inspire.blog_jpa.features.comment.domain.entity.CommentEntity;
import com.inspire.blog_jpa.features.comment.repository.CommentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final UserRepository userRepository;
    private final CommentRepository commentRepository;
    private final BlogRepository blogRepository;
    
    public CommentResponseDTO write(CommentRequestDTO request){
        System.out.println("debug >>> comment service write");
        BlogEntity blog = blogRepository.findById(request.getBlogId())
            .orElseThrow(()->new RuntimeException("Blog Not Found!!"));
        
        CommentEntity savedComment = commentRepository.save(request.toEntity(blog));

        return CommentResponseDTO.fromEntity(savedComment);
            
    }

    public void delete(Integer id){
        System.out.println("debug >>> comment service delete");
        commentRepository.deleteById(id);
    }

    @Transactional
    public CommentResponseDTO update(Integer id, CommentRequestDTO comment){
        CommentEntity entity = commentRepository.findById(id)
                                .orElseThrow(() -> new RuntimeException("Comment Not Found!!"));

        entity.updateComment(comment.getComment());

        return CommentResponseDTO.fromEntity(entity);
    }

    private String getAuthEmail(){
        return SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
    }
}
