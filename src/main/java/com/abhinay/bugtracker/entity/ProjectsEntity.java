package com.abhinay.bugtracker.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "bugs")
public class ProjectsEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "project_title", length = 300)
    private String project_title;

    @Column(name = "project_id")
    private Integer projectId;

    public ProjectsEntity() {}
}
