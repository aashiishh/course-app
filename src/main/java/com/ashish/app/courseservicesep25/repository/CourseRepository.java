package com.ashish.app.courseservicesep25.repository;

import com.ashish.app.courseservicesep25.enums.CourseType;
import com.ashish.app.courseservicesep25.entity.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<CourseEntity, Integer> {
    long countByCourseType(CourseType courseType);
}
