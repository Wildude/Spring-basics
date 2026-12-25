package com.example.bsx.proxy;

import org.springframework.stereotype.Component;

import com.example.bsx.model.Comment;

@Component 
public class EmailCommentNotificationProxy 
implements CommentNotificationProxy {
    @Override 
    public void sendComment(Comment comment){
        System.out.println(" Sending notification for comment: " + comment.getText());
    }
}
