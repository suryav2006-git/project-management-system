package com.surya.service;

import java.util.List;

import com.surya.exception.ProjectException;
import com.surya.modal.Chat;
import com.surya.modal.Project;
import com.surya.modal.User;

public interface ProjectService {

    Project createProject( Project project, User user) throws ProjectException;

    List<Project> getProjectByTeam(User user , String category, String tag) throws ProjectException;

    Project getProjectById( Long projectId ) throws ProjectException;

    void deleteProject(Long projectId, Long userId) throws ProjectException;

    Project updateProject(Project updatedProject, Long id) throws ProjectException;

    void addUserToProject(Long projectId, Long userId ) throws ProjectException;

    void removeUserToProject(Long projectId, Long userId ) throws ProjectException;

    Chat getChatByProjectId(Long projectId) throws ProjectException;

    List<Project> searchProjects(String keyword, User user) throws ProjectException; 

    
} 