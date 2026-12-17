package com.surya.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.surya.exception.IssueException;
import com.surya.exception.UserException;
import com.surya.modal.Comment;

@Service
public interface CommentService {

    Comment createComment(Long issueId, Long userId, String comment) throws UserException, IssueException;

    void deleteComment(Long commentId, Long userId) throws UserException, IssueException;


    List<Comment> findCommentByIssueId(Long issueId);


}
