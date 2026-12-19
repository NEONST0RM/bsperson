package com.example.bsperson;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

import java.time.LocalDateTime;

@Embeddable //integrable
public class Audit {
    @Column(name="create_at")
    private LocalDateTime createAt;
    @Column(name="update_at")
    private LocalDateTime updateAt;

    @PrePersist
    public void prePersist(){
        System.out.println("evento del ciclo de vida del entity pre-persist");
        this.createAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate(){
        System.out.println("evento del ciclo de vida del entity pre-update");
        this.updateAt = LocalDateTime.now();
    }
}