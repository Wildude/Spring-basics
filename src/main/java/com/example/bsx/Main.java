package com.example.bsx;

import java.util.logging.Logger;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.bsx.config.ProjectConfig;


//import com.example.bsx.repository.*;
//import com.example.bsx.proxy.*;
import com.example.bsx.service.*;

import com.example.bsx.model.Comment;


public class Main {
    private static Logger logger = Logger.getLogger(Main.class.getName());
    public static void main(String[] args){
        // create the spring context
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        var commentService = context.getBean(CommentService.class);
        Comment comment = new Comment();
        comment.setAuthor("Laurentiu");
        comment.setText("Demo comment");
        String value = commentService.publishComment(comment);
        logger.info(value);
        context.close();
    }
}
