package com.school_manage.dto;


import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "subjects")
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String subjectName;


    private Integer maxMarks;

    // One subject → many results
    @OneToMany(mappedBy = "subject", cascade = CascadeType.ALL)
    private List<Result> results;
}
