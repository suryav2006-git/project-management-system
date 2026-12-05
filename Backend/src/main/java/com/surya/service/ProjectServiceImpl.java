package com.surya.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.surya.modal.Chat;
import com.surya.modal.Project;
import com.surya.modal.User;
import com.surya.repository.ProjectRepository;

public class ProjectServiceImpl implements ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    


    @Override
    public Project createProject(Project project, User user) throws Exception {
        

        return null;
    }

    @Override
    public List<Project> getProjectByTeam(User user, String category, String tag) throws Exception {
        return null;
    }

    @Override
    public Project getProjectById(Long projectId) throws Exception {
        return null;
    }

    @Override
    public void deleteProject(Long projectId, Long userId) throws Exception {
        return ;
    }

    @Override
    public Project updateProject(Project updatedProject, Long id) throws Exception {
        return null;
    }

    @Override
    public void addUserToProject(Long projectId, Long userId) throws Exception {
        return ;
    }

    @Override
    public void removeUserToProject(Long projectId, Long userId) throws Exception {
        return ;
    }

    @Override
    public Chat getChatByProjectId(Long projectId) throws Exception {
       return null;
    }

}
