package com.ashish.app.courseservicesep25;

import com.ashish.app.courseservicesep25.first_project_pkg_to_show_condition.DataSourceConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CourseServiceSep25Application /* implements CommandLineRunner */ {

    @Autowired
    private DataSourceConfig dataSourceConfig;

    public static void main(String[] args) {
        SpringApplication.run(CourseServiceSep25Application.class, args);
    }

    /*@Override
    public void run(String... args) throws Exception {
        dataSourceConfig.makeConnection();
    }*/
}
