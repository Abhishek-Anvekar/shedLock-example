package com.ganpati.shedLock_example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShedLock {
    @Id
    private String name; //Name of Task (given while scheduling task)
    private LocalDateTime lockUntil; // until what time you want to apply a lock and don't want to release it.
    private LocalDateTime lockedAt; // when you applied lock
    private String lockedBy; // which instance applied the lock
}
