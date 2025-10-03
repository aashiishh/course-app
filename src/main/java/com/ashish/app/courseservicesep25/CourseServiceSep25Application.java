package com.ashish.app.courseservicesep25;

import com.ashish.app.courseservicesep25.enums.CourseName;
import com.ashish.app.courseservicesep25.first_project_pkg_to_show_condition.DataSourceConfig;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(title = "Course Service", version = "v 3.0", description = "Course API CRUD Operation"))
public class CourseServiceSep25Application /* implements CommandLineRunner */ {

    @Autowired
    private DataSourceConfig dataSourceConfig;

    public static void main(String[] args) {
        SpringApplication.run(CourseServiceSep25Application.class, args);
        System.out.println(String.valueOf(CourseName.C));
        System.out.println(CourseName.C);
    }

    /*@Override
    public void run(String... args) throws Exception {
        dataSourceConfig.makeConnection();
    }*/
}
