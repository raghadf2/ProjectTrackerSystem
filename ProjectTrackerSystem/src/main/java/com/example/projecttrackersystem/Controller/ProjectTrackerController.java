package com.example.projecttrackersystem.Controller;

import com.example.projecttrackersystem.ApiResponse.ApiResponse;
import com.example.projecttrackersystem.Model.ProjectTracker;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectTrackerController {

    ArrayList<ProjectTracker> projects = new ArrayList<>();

    @PostMapping("/add")
    public ApiResponse addProject(@RequestBody ProjectTracker p){
        projects.add(p);
        return new ApiResponse("Project successfully added");
    }

    @GetMapping("/get")
    public ArrayList<ProjectTracker> getProject(){
        return projects;
    }

    @PutMapping("/update/{id}")
    public ApiResponse updateProject(@PathVariable String id,@RequestBody ProjectTracker p){
        for(int i=0;i<projects.size();i++){
            if(projects.get(i).getId().equals(id)){
                p.setId(id);
                projects.set(i,p);
                return new ApiResponse("Project successfully updated");
            }
        }
        return new ApiResponse("Project not found");
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteProject(@PathVariable String id){
        for(int i =0;i<projects.size();i++){
            if(projects.get(i).getId().equals(id)){
                projects.remove(i);
                return new ApiResponse("Project successfully deleted");
            }
        }
        return new ApiResponse("Project not found");
    }

    @PutMapping("/change/{id}")
    public ApiResponse changeStatus(@PathVariable String id){
        for(ProjectTracker p : projects){
            if(p.getId().equals(id)){
                p.setStatus(!p.isStatus());
                return new ApiResponse("Project status successfully changed");
            }
        }
        return new ApiResponse("Project not found");
    }

    @GetMapping("/search/{title}")
    public ProjectTracker searchByTitle(@PathVariable String title){
        for(ProjectTracker p : projects){
            if(p.getTitle().equals(title)){
                return p;
            }
        }
        return null;
    }

    @GetMapping("/company/{companyName}")
    public ArrayList<ProjectTracker> getByCompanyName(@PathVariable String companyName){
        ArrayList<ProjectTracker> result = new ArrayList<>();

        for(ProjectTracker p : projects){
            if(p.getCompanyName().equalsIgnoreCase(companyName)){
                result.add(p);
            }
        }
        return result;
    }

}
