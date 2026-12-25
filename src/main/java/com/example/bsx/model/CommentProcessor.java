package com.example.bsx.model;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component 
@Scope (BeanDefinition.SCOPE_PROTOTYPE)
public class CommentProcessor {
    private Comment comment;
    public void setComment(Comment comment){
        this.comment = comment;
    }

    public Comment getComment() {
        return comment;
    }
    public void processComment(Comment comment) {
        // process comment
    }
    public void validateComment(Comment comment) {
        // validate comment
    }
}
