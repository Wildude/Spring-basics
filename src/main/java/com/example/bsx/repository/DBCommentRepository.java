package com.example.bsx.repository;

import org.springframework.stereotype.Repository;

import com.example.bsx.model.Comment;

@Repository  
public class DBCommentRepository 
implements CommentRepository {
    @Override 
    public void storeComment(Comment comment) {
        System.out.println(" Storing comment: " + comment.getText());
    }
}
