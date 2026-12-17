package com.surya.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.surya.exception.IssueException;
import com.surya.exception.ProjectException;
import com.surya.exception.UserException;
import com.surya.modal.Issue;
import com.surya.request.IssueRequest;

@Service
public interface IssueService {
 
    Optional<Issue> getIssueById(Long issueId) throws IssueException;

    List<Issue> getIssueByProjectId(Long projectId) throws IssueException;
    
    Issue createIssue(IssueRequest issue, Long userId ) throws UserException, IssueException, ProjectException;

    String deleteIssue(String issuId, Long userId) throws IssueException, UserException;

    Issue addUserToIssue(Long issueId, Long userId) throws UserException, IssueException;

    Issue updateStatus(Long issueId, String status) throws IssueException;
 
}
