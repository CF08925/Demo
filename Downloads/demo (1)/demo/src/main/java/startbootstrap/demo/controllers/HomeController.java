package startbootstrap.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import startbootstrap.demo.dtos.projects.ProjectDto;
import startbootstrap.demo.services.ProjectService;


import java.util.List;

@Controller
public class HomeController {
    private  final ProjectService projectService;

    public HomeController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping("/")
    public String home(Model model) {
        List<ProjectDto> projects = projectService.getProjects();
        model.addAttribute("projects",projects);
        return "index.html";
    }



}
