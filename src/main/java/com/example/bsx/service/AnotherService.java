package com.example.bsx.service;

import org.springframework.stereotype.Component;

import com.example.bsx.model.Comment;
import com.example.bsx.proxy.CommentNotificationProxy;
import com.example.bsx.repository.CommentRepository;

@Component 
public class AnotherService {
    private CommentNotificationProxy commentNotificationProxy;

    public AnotherService(CommentNotificationProxy commentNotificationProxy){
        this.commentNotificationProxy = commentNotificationProxy;
    }
    public void sendComment(Comment comment) {
        commentNotificationProxy.sendComment(comment);
    }
}
