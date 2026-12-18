package com.surya.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.surya.modal.Chat;
import com.surya.modal.Invitation;
import com.surya.modal.Project;
import com.surya.modal.User;
import com.surya.request.InviteRequest;
import com.surya.response.MessageResponse;
import com.surya.service.InvitationService;
import com.surya.service.ProjectService;
import com.surya.service.UserService;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @Autowired
    private InvitationService invitationService;

    @Autowired
    private UserService userService;


    @GetMapping
    public ResponseEntity<List<Project>> getProjects(
            @RequestParam(required = false) String categrory,
            @RequestParam(required = false) String tag,
            @RequestHeader("Authorization") String jwt
        ) throws Exception {

        User user = userService.findUserProfileByJwt(jwt);

        List<Project> projects = projectService.getProjectByTeam(user, categrory, tag);

        return new ResponseEntity<>(projects, HttpStatus.OK);
    }

    @GetMapping("/{projectId}")
    public ResponseEntity<Project> getProjetById(
            @PathVariable Long projectId,
            @RequestHeader("Authorization") String jwt
        ) throws Exception {

        userService.findUserProfileByJwt(jwt);

        Project project = projectService.getProjectById(projectId);

        return new ResponseEntity<>(project, HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Project>> searchProjects(
            @RequestParam(required = false) String keyword,
            @RequestHeader("Authorization") String jwt
        ) throws Exception {

        User user = userService.findUserProfileByJwt(jwt);

        List<Project> projects = projectService.searchProjects(keyword, user);

        return new ResponseEntity<>(projects, HttpStatus.OK);
    }




    @PostMapping
    public ResponseEntity<Project> createProject(
            @RequestHeader("Authorization") String jwt,
            @RequestBody Project project
        ) throws Exception {

        User user = userService.findUserProfileByJwt(jwt);

        Project createdProject = projectService.createProject(project, user);

        return new ResponseEntity<>(createdProject, HttpStatus.CREATED);
    }


    @PatchMapping("/{projectId}")
    public ResponseEntity<Project> updateProject(
            @PathVariable Long projectId,
            @RequestHeader("Authorization") String jwt,
            @RequestBody Project project
        ) throws Exception {

        userService.findUserProfileByJwt(jwt);

        Project updatedProject = projectService.updateProject(project, projectId);

        return new ResponseEntity<>(updatedProject, HttpStatus.OK);
    }

    @DeleteMapping("/{projectId}")
    public ResponseEntity<MessageResponse> deleteProject(
            @PathVariable Long projectId,
            @RequestHeader("Authorization") String jwt
        ) throws Exception {

        User user = userService.findUserProfileByJwt(jwt);

        projectService.deleteProject(projectId, user.getId());

        MessageResponse messageResponse  = new MessageResponse("Project Deleted Successfully");

        return new ResponseEntity<>(messageResponse, HttpStatus.OK);
    }


   @GetMapping("/{projectId}/chat")
    public ResponseEntity<Chat> getChatByProjetId(
            @PathVariable Long projectId,
            @RequestHeader("Authorization") String jwt
        ) throws Exception {

        userService.findUserProfileByJwt(jwt);

        Chat chat = projectService.getChatByProjectId(projectId);

        return new ResponseEntity<>(chat, HttpStatus.OK);
    }


    @PostMapping("/invite")
    public ResponseEntity<MessageResponse> inviteProject(
            @RequestBody InviteRequest request,
            @RequestHeader("Authorization") String jwt
        ) 
        throws Exception {

        invitationService.sendInvitation(request.getEmail(), request.getProjectId());

        MessageResponse response = new MessageResponse("User Invitation Sent");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    @GetMapping("/accept_invitation")
    public ResponseEntity<Invitation> acceptInviteProject(
            @RequestParam String token,
            @RequestHeader("Authorization") String jwt
        ) 
        throws Exception {

        User user = userService.findUserProfileByJwt(jwt);

        Invitation invitation = invitationService.acceptInvitation(token, user.getId());

        projectService.addUserToProject(invitation.getProjectId(), user.getId());

        return new ResponseEntity<>(invitation, HttpStatus.ACCEPTED);
    }





}
