package startbootstrap.demo.services;



import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;
import startbootstrap.demo.dtos.projects.ProjectCreateDto;
import startbootstrap.demo.dtos.projects.ProjectDto;

import java.util.List;

public interface ProjectService {
    List<ProjectDto> getProjects();


    void createProject(@Valid ProjectCreateDto projectCreateDto, MultipartFile image);

    void delete(Long id);
}
