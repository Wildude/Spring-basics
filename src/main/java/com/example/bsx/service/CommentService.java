package com.example.bsx.service;

import com.example.bsx.proxy.CommentNotificationProxy;
import com.example.bsx.repository.CommentRepository;

import java.util.logging.Logger;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import com.example.bsx.annotation.ToLog;
import com.example.bsx.model.Comment;
//import com.example.bsx.model.CommentProcessor;

@Service  
public class CommentService {
    // Java logging API logger
    private Logger logger = Logger.getLogger(CommentService.class.getName());
    private final CommentRepository commentRepository;
    private final CommentNotificationProxy commentNotificationProxy;

    public CommentService(
        CommentRepository commentRepository,
        @Qualifier ("EMAIL") CommentNotificationProxy commentNotificationProxy
    ) {
        this.commentRepository = commentRepository;
        this.commentNotificationProxy = commentNotificationProxy;
    }
    // pointcut for AOP
    public String publishComment(Comment comment){
        logger.info("Publishing comment: " + comment.getText());
        commentRepository.storeComment(comment);
        commentNotificationProxy.sendComment(comment);
        return "SUCCESS";
    }
    @ToLog 
    public String deleteComment(Comment comment){
        logger.info("Deleting comment: " + comment.getText());
        return "SUCCESS";
    }

}
