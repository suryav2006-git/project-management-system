package com.surya.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.surya.exception.IssueException;
import com.surya.exception.ProjectException;
import com.surya.exception.UserException;
import com.surya.modal.Issue;
import com.surya.modal.Project;
import com.surya.modal.User;
import com.surya.repository.IssueRepository;
import com.surya.request.IssueRequest;
import com.surya.service.IssueService;
import com.surya.service.ProjectService;
import com.surya.service.UserService;

@Service
public class IssueServiceImpl implements IssueService {

    @Autowired
    private IssueRepository issueRepository;

    @Autowired
    private ProjectService projectService;

    @Autowired
    private UserService userService;

    @Override
    public Issue getIssueById(Long issueId) throws IssueException {

        Optional<Issue> issue =  issueRepository.findById(issueId);

        if(issue != null) {
            return issue.get();
        }
        
        throw new IssueException("No Issue Found With ID : "+issueId);
    }

    @Override
    public List<Issue> getIssueByProjectId(Long projectId) throws IssueException {

        return issueRepository.findByProjectId(projectId);
    }

    @Override
    public Issue createIssue(IssueRequest issueRequest, User user) throws UserException, IssueException, ProjectException {

        Project project = projectService.getProjectById(issueRequest.getProjectId());

        Issue issue = new Issue();

        issue.setTitle(issueRequest.getTitle());
        issue.setDescription(issueRequest.getDescription());
        issue.setStatus(issueRequest.getStatus());
        issue.setProjectId(issueRequest.getProjectId());
        issue.setDueDate(issueRequest.getDueDate());
        issue.setPriority(issueRequest.getPriority());

        issue.setProject(project);

        return issueRepository.save(issue);
    }

    @Override
    public void deleteIssue(Long issueId, Long userId) throws IssueException, UserException {

        getIssueById(issueId);
        
        issueRepository.deleteById(issueId);;
    }

    @Override
    public Issue addUserToIssue(Long issueId, Long userId) throws UserException, IssueException {
        
        User user = userService.findUserById(userId);
        Issue issue = getIssueById(issueId);

        issue.setAssignee(user);
        return issueRepository.save(issue);

    }

    @Override
    public Issue updateStatus(Long issueId, String status) throws IssueException {

        Issue issue = getIssueById(issueId);

        issue.setStatus(status);

        return issueRepository.save(issue) ;
    }

}
