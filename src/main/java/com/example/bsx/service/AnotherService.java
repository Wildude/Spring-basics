package com.example.bsx.service;

import org.springframework.stereotype.Service;

import com.example.bsx.model.Comment;
import com.example.bsx.proxy.CommentNotificationProxy;

@Service  
public class AnotherService {
    private CommentNotificationProxy commentNotificationProxy;

    public AnotherService(CommentNotificationProxy commentNotificationProxy){
        this.commentNotificationProxy = commentNotificationProxy;
    }
    public void sendComment(Comment comment) {
        commentNotificationProxy.sendComment(comment);
    }
}
