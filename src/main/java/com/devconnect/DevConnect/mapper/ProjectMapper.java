package com.devconnect.DevConnect.mapper;

import com.devconnect.DevConnect.dto.project.DeveloperSummaryDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Project;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProjectMapper {

    public ProjectResponseDTO toResponse(Project project) {
        ProjectResponseDTO response = new ProjectResponseDTO();
        response.setId(project.getProjectId());
        response.setProjectTitle(project.getProjectTitle());
        response.setDescription(project.getDescription());
        response.setGithubUrl(project.getGithubUrl());
        response.setTechStack(project.getTechStack() == null
                ? List.of()
                : project.getTechStack().stream()
                        .map(skill -> skill.getName())
                        .sorted()
                        .collect(Collectors.toList()));
        response.setOwner(toDeveloperSummary(project.getOwner()));
        response.setMemberCount(project.getMembers() == null ? 0 : project.getMembers().size());
        response.setCreatedAt(project.getCreatedAt());
        return response;
    }

    private DeveloperSummaryDTO toDeveloperSummary(Developer developer) {
        if (developer == null) {
            return null;
        }

        DeveloperSummaryDTO summary = new DeveloperSummaryDTO();
        summary.setId(developer.getDeveloperId());
        summary.setName(developer.getName());
        summary.setEmail(developer.getEmail());
        return summary;
    }
}
