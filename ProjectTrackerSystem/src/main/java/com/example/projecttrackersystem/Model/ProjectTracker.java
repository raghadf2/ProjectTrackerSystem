package com.example.projecttrackersystem.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProjectTracker {

    private String id;
    private String title;
    private String description;
    private boolean status;
    private String companyName;
}
