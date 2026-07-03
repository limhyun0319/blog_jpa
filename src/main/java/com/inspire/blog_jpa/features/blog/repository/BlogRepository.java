package com.inspire.blog_jpa.features.blog.repository;

import java.util.Optional;

import org.apache.ibatis.annotations.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.inspire.blog_jpa.features.blog.domain.entity.BlogEntity;

@Repository
public interface BlogRepository extends JpaRepository<BlogEntity, Integer>{
    @Query("""
            SELECT      B
            FROM        BlogEntity B
            LEFT JOIN   FETCH B.comments
            WHERE       B.blogId = :blogId
    """)
    public Optional<BlogEntity> findByComments(@Param("blogId") Integer blogId);

}
