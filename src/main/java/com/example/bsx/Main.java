package com.example.bsx;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.bsx.config.ProjectConfig;


//import com.example.bsx.repository.*;
//import com.example.bsx.proxy.*;
import com.example.bsx.service.*;

import com.example.bsx.model.Comment;


public class Main {
    public static void main(String[] args){
        // create the spring context
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);

        var CommentService = context.getBean(CommentService.class);
        Comment comment = new Comment();
        comment.setAuthor("Laurentiu");
        comment.setText("Demo comment");

        var AnotherService = context.getBean(AnotherService.class);

        CommentService.publishComment(comment);
        AnotherService.sendComment(comment);
        context.close();
    }
}
