package com.surya.service;

import java.util.List;

import com.surya.modal.Chat;
import com.surya.modal.Project;
import com.surya.modal.User;

public interface ProjectService {

    Project createProject( Project project, User user) throws Exception;

    List<Project> getProjectByTeam(User user , String category, String tag) throws Exception;

    Project getProjectById( Long projectId ) throws Exception;

    void deleteProject(Long projectId, Long userId) throws Exception;

    Project updateProject(Project updatedProject, Long id) throws Exception;

    void addUserToProject(Long projectId, Long userId ) throws Exception;

    void removeUserToProject(Long projectId, Long userId ) throws Exception;

    Chat getChatByProjectId(Long projectId) throws Exception;

    List<Project> searchProjects(String keyword, User user) throws Exception; 

    
} 