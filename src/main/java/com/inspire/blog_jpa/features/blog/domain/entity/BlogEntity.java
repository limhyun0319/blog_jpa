package com.inspire.blog_jpa.features.blog.domain.entity;

import java.util.ArrayList;
import java.util.List;

import com.inspire.blog_jpa.features.comment.domain.entity.CommentEntity;
import com.inspire.blog_jpa.features.user.domain.entity.UserEntity;

import jakarta.annotation.Generated;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "JPA_BLOG_TBL")

@Builder
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class BlogEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "blogId")
    private Integer blogId;

    @Column(nullable=false, length = 200)
    private String title;

    @Column(nullable=false, length = 200)
    private String content;

    //private String email;

    // 외래키
    // fetch : select * from user where id=x; blog 조회하지않음.
    // optional : null 허용하지않음
    @ManyToOne(fetch = FetchType.LAZY , optional = false)
    @JoinColumn(name = "email")
    private UserEntity author;

    // 댓글 Comment
    @OneToMany( mappedBy = "blog", 
                cascade = CascadeType.ALL,
                orphanRemoval = false)
    private List<CommentEntity> comments = new ArrayList<>();
    
}
