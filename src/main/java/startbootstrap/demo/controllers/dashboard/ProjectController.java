package startbootstrap.demo.controllers.dashboard;

import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import startbootstrap.demo.dtos.projects.ProjectCreateDto;
import startbootstrap.demo.dtos.projects.ProjectDto;
import startbootstrap.demo.services.ProjectService;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class ProjectController {
   private final ProjectService projectService;
   private final ModelMapper modelMapper;

    public ProjectController(ProjectService projectService, ModelMapper modelMapper) {
        this.projectService = projectService;
        this.modelMapper = modelMapper;
    }

    @GetMapping("/projects")
    public String projects(Model model){
        List<ProjectDto> projects = projectService.getProjects();
        model.addAttribute("projects", projects);
        return "dashboard/projects/index.html";
    }

    @GetMapping("/projects/create")
    public String create(Model model){
        model.addAttribute("projectCreateDto", new ProjectCreateDto());
        return "dashboard/projects/create.html";
    }

    @PostMapping("/projects/create")
    public String create(@Valid ProjectCreateDto projectCreateDto, BindingResult bindingResult, org.springframework.web.multipart.MultipartFile image){
        if(bindingResult.hasErrors()){
            return "/dashboard/projects/create";
        }
        projectService.createProject(projectCreateDto, image);
        return "redirect:/admin/projects";
    }

    @PostMapping("/projects/delete/{id}")
    public String delete(@PathVariable Long id){
        projectService.delete(id);
        return "redirect:/admin/projects";
    }

}
