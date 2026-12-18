package com.surya.DTO;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.surya.modal.Project;
import com.surya.modal.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IssueDTO {

    private Long id;

    private String title;

    private String description;

    private String status;

    private Long projectId;

    private String priority;

    private LocalDate dueDate;

    private List<String> tags = new ArrayList<>();

    private Project project;

    // Exclude Assignee During Serialization
    private User assignee;

}
