package com.surya.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.surya.exception.IssueException;
import com.surya.exception.ProjectException;
import com.surya.exception.UserException;
import com.surya.modal.Issue;
import com.surya.modal.User;
import com.surya.request.IssueRequest;

@Service
public interface IssueService {
 
    Issue getIssueById(Long issueId) throws IssueException;

    List<Issue> getIssueByProjectId(Long projectId) throws IssueException;
    
    Issue createIssue(IssueRequest issue, User user ) throws UserException, IssueException, ProjectException;

    void deleteIssue(Long issueId, Long userId) throws IssueException, UserException;

    Issue addUserToIssue(Long issueId, Long userId) throws UserException, IssueException;

    Issue updateStatus(Long issueId, String status) throws IssueException;
 
}
