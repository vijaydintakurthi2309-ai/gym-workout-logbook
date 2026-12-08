
package com.example.studentcrud.repository;

import com.example.studentcrud.model.Workout;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkoutRepository extends JpaRepository<Workout, Long> {
}

