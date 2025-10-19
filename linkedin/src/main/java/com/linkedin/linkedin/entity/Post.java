package com.linkedin.linkedin.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.Date;
import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(length = 5000)
    private String content;

    private String postedBy;
    private String img;

    @Temporal(TemporalType.TIMESTAMP)
    private Date date;

    @Builder.Default
    private int likeCount = 0;

    @Builder.Default
    private int viewCount = 0;

    @ElementCollection
    private List<String> tags;
}