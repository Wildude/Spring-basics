package com.example.bsx.repository;

import org.springframework.stereotype.Component;

import com.example.bsx.model.Comment;

@Component 
public class DBCommentRepository 
implements CommentRepository {
    @Override 
    public void storeComment(Comment comment) {
        System.out.println(" Storing comment: " + comment.getText());
    }
}
