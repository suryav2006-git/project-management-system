package com.surya.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.surya.exception.IssueException;
import com.surya.exception.ProjectException;
import com.surya.exception.UserException;
import com.surya.modal.Comment;
import com.surya.modal.User;
import com.surya.request.CreateCommentRequest;
import com.surya.response.MessageResponse;
import com.surya.service.CommentService;
import com.surya.service.UserService;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/comments")
public class CommentController {

    private final CommentService commentService;
    private final UserService userService;


    @PostMapping
    public ResponseEntity<Comment> createComment(
        @RequestBody CreateCommentRequest request,
        @RequestHeader("Authorization") String jwt
    )
    throws UserException, IssueException, ProjectException {

        User user = userService.findUserProfileByJwt(jwt);
        Comment createdComment = commentService.createComment(
            request.getIssueId(), user.getId(),request.getContent() 
        );

        return new ResponseEntity<>(createdComment, HttpStatus.CREATED);
    }



    @DeleteMapping("/{commentId}")
    public ResponseEntity<MessageResponse> deleteComment(
        @PathVariable Long commentId,
        @RequestHeader("Authorization") String jwt
    )
    throws UserException, IssueException, ProjectException {

        User user = userService.findUserProfileByJwt(jwt);

        commentService.deleteComment(commentId, user.getId());

        MessageResponse response = new MessageResponse();
        response.setMessage("Comment Deleted Successfully");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }



    @GetMapping("/{issueId}")
    public ResponseEntity<List<Comment>> getCommentsByIssueId(
        @PathVariable Long issueId
    ) {

        List<Comment> comments = commentService.findCommentByIssueId(issueId);
        return new ResponseEntity<>(comments, HttpStatus.OK);
    }





}
