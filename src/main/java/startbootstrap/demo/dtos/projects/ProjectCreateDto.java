package startbootstrap.demo.dtos.projects;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjectCreateDto {
    @NotNull
    @Size(min=3, max=30, message = "Ad minimum 3 simvoldan ibaret olmalidi")
    private String name;
    @NotNull
    @Size(min=3, max=30, message = "Şəkil əlavə olunmalıdır")
    private String photoUrl;
}
