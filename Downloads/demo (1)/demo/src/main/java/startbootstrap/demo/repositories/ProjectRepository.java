package startbootstrap.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import startbootstrap.demo.models.Project;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project,Long>{
    @Query("select m from Project m order by m.id desc limit 6")
    List<Project> getProjects();
}
