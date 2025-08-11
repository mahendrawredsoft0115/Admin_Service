package com.project.admin.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.UUID;

/**
 * Entity to track monthly user growth, backed by created_at timestamp.
 */
@Entity
@Table(name = "user_growth")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserGrowth {

    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "id", updatable = false)
    private UUID id;

    @Column(name = "month")
    private YearMonth month;

    @Column(name = "user_count")
    private long count;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "recorded_date")
    private LocalDate recordedDate; // optional tracking field

}
