package org.microservice.taskservice.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TaskDto {

    private Integer id;

    @NotBlank(message = "done alanı boş bırakılamaz")
    private Boolean done;

    @NotBlank(message = "title alanı boş bırakılamaz")
    private String title;

    private Integer userId;
}
