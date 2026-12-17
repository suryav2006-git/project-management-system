package com.surya.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.surya.exception.InvitationException;
import com.surya.exception.ProjectException;
import com.surya.exception.UserException;
import com.surya.modal.Chat;
import com.surya.modal.Project;
import com.surya.modal.User;
import com.surya.repository.ProjectRepository;
import com.surya.service.ChatService;
import com.surya.service.ProjectService;
import com.surya.service.UserService;

@Service
public class ProjectServiceImpl implements ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private ChatService chatService;

    @Autowired
    private UserService userService;

    @Override
    public Project createProject(Project project, User user) throws ProjectException {

        Project createdProject = new Project();

        createdProject.setOwner(user);
        createdProject.setTags(project.getTags());
        createdProject.setName(project.getName());
        createdProject.setCategory(project.getCategory());
        createdProject.setDescription(project.getDescription());
        createdProject.getTeam().add(user);

        Project savedProject = projectRepository.save(createdProject);

        Chat chat = new Chat();
        chat.setProject(savedProject);

        Chat projectChat = chatService.createChat(chat);

        savedProject.setChat(projectChat);

        return savedProject;
    }

    @Override
    public List<Project> getProjectByTeam(User user, String category, String tag) throws ProjectException {

        List<Project> projects = projectRepository.findByTeamContainingOrOwner(user, user);

        if(category != null) {
            projects = projects.stream().filter(project -> project.getCategory().equals(category))
                                        .collect(Collectors.toList());
        }

        if(tag != null) {
            projects = projects.stream().filter(project -> project.getTags().contains(tag))
                                        .collect(Collectors.toList());
        }
        return projects;
    }

    @Override
    public Project getProjectById(Long projectId) throws ProjectException {

        Optional<Project> optionalProject = projectRepository.findById(projectId);

        if(optionalProject.isEmpty()) {
            throw new InvitationException("Project Not Found With ID : "+ projectId);
        }

        return optionalProject.get();
    }

    @Override
    public void deleteProject(Long projectId, Long userId) throws ProjectException {

        getProjectById(projectId);

        projectRepository.deleteById(projectId);

    }

    @Override
    public Project updateProject(Project updatedProject, Long id) throws ProjectException {

        Project project = getProjectById(id);

        project.setName(updatedProject.getName());
        project.setDescription(updatedProject.getDescription());
        project.setTags(updatedProject.getTags());


        return projectRepository.save(project);
    }

    @Override
    public void addUserToProject(Long projectId, Long userId) throws ProjectException, UserException {

        Project project = getProjectById(projectId);
        User user = userService.findUserById(userId);

        if(!project.getTeam().contains(user)) {
            project.getChat().getUsers().add(user);
            project.getTeam().add(user);
        }
        projectRepository.save(project);
        
    }

    @Override
    public void removeUserToProject(Long projectId, Long userId) throws ProjectException, UserException {

        Project project = getProjectById(projectId);
        User user = userService.findUserById(userId);

        if(project.getTeam().contains(user)) {
            project.getChat().getUsers().remove(user);
            project.getTeam().remove(user);
            
        }

        projectRepository.save(project);
    }

    @Override
    public Chat getChatByProjectId(Long projectId) throws ProjectException {

        Project project = getProjectById(projectId);



        return project.getChat();
    }

    @Override
    public List<Project> searchProjects(String keyword, User user) throws ProjectException {

        return projectRepository.findByNameContainingAndTeamContains(keyword, user);
        
    }




}
