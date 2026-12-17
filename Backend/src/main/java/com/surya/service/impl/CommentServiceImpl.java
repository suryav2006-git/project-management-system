package com.surya.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.surya.exception.IssueException;
import com.surya.exception.UserException;
import com.surya.modal.Comment;
import com.surya.modal.Issue;
import com.surya.modal.User;
import com.surya.repository.CommentRepository;
import com.surya.repository.IssueRepository;
import com.surya.repository.UserRepository;
import com.surya.service.CommentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final IssueRepository issueRepository;
    private final UserRepository userRepository;
    private final CommentRepository commentRepository;


    @Override
    public Comment createComment(Long issueId, Long userId, String content) throws UserException, IssueException {

        Optional<Issue> issueOptional = issueRepository.findById(issueId);
        Optional<User> userOptional = userRepository.findById(userId);

        if(issueOptional.isEmpty()) {
            throw new IssueException("Issue Not Found With ID : "+ issueId);
        }

        if(userOptional.isEmpty()) {
            throw new UserException("User Not Found With Id : "+ userId);
        }

        Issue issue = issueOptional.get();
        User user = userOptional.get();

        Comment comment = new Comment();

        comment.setIssue(issue);
        comment.setUser(user);
        comment.setContent(content);
        comment.setCreatedDateTime(LocalDateTime.now());

        Comment savedComment = commentRepository.save(comment);

        issue.getComments().add(savedComment);
        
        return savedComment;
    }

    @Override
    public void deleteComment(Long commentId, Long userId) throws UserException, IssueException {
        
        Optional<Comment> commentOptional = commentRepository.findById(commentId);
        Optional<User> userOptional = userRepository.findById(userId);

        if(commentOptional.isEmpty()) {
            throw new IssueException("Comment Not Found With ID : "+ commentId);
        }

        if(userOptional.isEmpty()) {
            throw new UserException("User Not Found With ID : "+ userId);
        }

        Comment comment = commentOptional.get();
        User user = userOptional.get();

        if(comment.getUser().equals(user)) {
            commentRepository.delete(comment);
        }
        else {
            throw new UserException("User With ID : "+ userId+" Does Not Have Permission To Delete This Comment!");
        }

        
    }

    @Override
    public List<Comment> findCommentByIssueId(Long issueId) {
        
        return commentRepository.findByIssueId(issueId);
    }

    





}
