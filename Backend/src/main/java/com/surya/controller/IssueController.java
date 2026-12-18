package com.surya.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.surya.DTO.IssueDTO;
import com.surya.exception.IssueException;
import com.surya.exception.ProjectException;
import com.surya.exception.UserException;
import com.surya.modal.Issue;
import com.surya.modal.User;
import com.surya.request.IssueRequest;
import com.surya.response.MessageResponse;
import com.surya.service.IssueService;
import com.surya.service.UserService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/issues")
public class IssueController {

    private final IssueService issueService;

    private final UserService userService;


    @GetMapping("/{issueId}")
    public ResponseEntity<Issue> getIssueById(
        @PathVariable Long issueId 
    )
    throws IssueException {

        return new ResponseEntity<>(issueService.getIssueById(issueId), HttpStatus.OK);
    }


    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<Issue>> getIssuesByProjectId(
        @PathVariable Long projectId
    )
    throws ProjectException {
        return new ResponseEntity<>(issueService.getIssueByProjectId(projectId), HttpStatus.OK);
    }


    @PostMapping
    public ResponseEntity<IssueDTO> createIssue(
        @RequestBody IssueRequest issue,
        @RequestHeader("Authorization") String token
    )
    throws UserException, IssueException, ProjectException, Exception {

        User user = userService.findUserProfileByJwt(token);

        Issue createdIssue = issueService.createIssue(issue, user);

        IssueDTO issueDTO = new IssueDTO();

        issueDTO.setDescription(createdIssue.getDescription());
        issueDTO.setDueDate(createdIssue.getDueDate());
        issueDTO.setId(createdIssue.getId());
        issueDTO.setPriority(createdIssue.getPriority());
        issueDTO.setProject(createdIssue.getProject());
        issueDTO.setProjectId(createdIssue.getProjectId());
        issueDTO.setStatus(createdIssue.getStatus());
        issueDTO.setTitle(createdIssue.getTitle());
        issueDTO.setTags(createdIssue.getTags());
        issueDTO.setAssignee(createdIssue.getAssignee());

        return new ResponseEntity<>(issueDTO, HttpStatus.CREATED);
    } 


    @DeleteMapping("/{issueId}")
    public ResponseEntity<MessageResponse> deleteIssue (
        @PathVariable("issueId") Long issueId,
        @RequestHeader("Authorization") String token
    )
    throws UserException, IssueException, ProjectException {

        User user = userService.findUserProfileByJwt(token);
        
        issueService.deleteIssue(issueId, user.getId());

        MessageResponse response = new MessageResponse();

        response.setMessage("Issue Deleted Successfully");
        
        return new ResponseEntity<>(response, HttpStatus.OK);
    }



    @PutMapping("/{issueId}/assignee/{userId}")
    public ResponseEntity<Issue> addUserToIssue(
        @PathVariable Long userId,
        @PathVariable Long issueId
    )
    throws UserException, ProjectException, IssueException {

        Issue issue = issueService.addUserToIssue(issueId, userId);

        return new ResponseEntity<>(issue, HttpStatus.OK);
    }


    
    @PutMapping("/{issueId}/status/{status}")
    public ResponseEntity<Issue> updateIssueStatus(
        @PathVariable String status,
        @PathVariable Long issueId
    ) throws IssueException {

        Issue updatedIssue = issueService.updateStatus(issueId, status);

        return new ResponseEntity<>(updatedIssue, HttpStatus.OK);

    }




}
