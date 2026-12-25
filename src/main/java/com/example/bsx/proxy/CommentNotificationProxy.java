package com.example.bsx.proxy;

import com.example.bsx.model.Comment;

public interface CommentNotificationProxy {
    void sendComment(Comment comment);
}
