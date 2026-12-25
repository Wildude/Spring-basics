package com.example.bsx;

//import java.util.function.Supplier;

//import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//import com.example.bsx.config.ProjectConfig;


import com.example.bsx.repository.*;
import com.example.bsx.proxy.*;
import com.example.bsx.service.CommentService;

import com.example.bsx.model.Comment;


public class Main {
    public static void main(String[] args){
        var commentRepository = new DBCommentRepository();
        var commentNotificationProxy = new EmailCommentNotificationProxy();

        var CommentService = new CommentService(commentRepository, commentNotificationProxy);
        Comment comment = new Comment();
        comment.setAuthor("Laurentiu");
        comment.setText("Demo comment");

        CommentService.publishComment(comment);
    }
}
