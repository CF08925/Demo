package startbootstrap.demo.services.impls;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import startbootstrap.demo.dtos.projects.ProjectCreateDto;
import startbootstrap.demo.dtos.projects.ProjectDto;
import startbootstrap.demo.models.Project;
import startbootstrap.demo.repositories.ProjectRepository;
import startbootstrap.demo.services.ProjectService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;

    @Resource
    private Cloudinary cloudinary;



    @Override
    public List<ProjectDto> getProjects() {
        List<Project> findprojects = projectRepository.findAll();
        List<ProjectDto>  projects = new ArrayList<>();
        for(Project project : findprojects){
            ProjectDto projectDto = new ProjectDto();
            projectDto.setId(project.getId());
            projectDto.setName(project.getName());
            projectDto.setPhotoUrl(project.getPhotoUrl());
            projects.add(projectDto);
        }



        return projects;
    }



    @Override
    public void createProject(ProjectCreateDto projectCreateDto, MultipartFile image) {
        // Explicit validation
        if (image == null || image.isEmpty()) {
            throw new IllegalArgumentException("Project image is required");
        }

        try {
            Map uploadResult = cloudinary.uploader().upload(image.getBytes(), ObjectUtils.emptyMap());
            String photoUrl = (String) uploadResult.get("url");

            Project project = new Project();
            project.setName(projectCreateDto.getName());
            project.setPhotoUrl(photoUrl);
            projectRepository.save(project);
        } catch (IOException e) {
            throw new RuntimeException("Image upload failed", e);
        }
    }

    @Override
    public void delete(Long id) {
        if (projectRepository.existsById(id)) {
            projectRepository.deleteById(id);
        } else {
            throw new IllegalArgumentException("Project with ID " + id + " not found");
        }
    }
}
