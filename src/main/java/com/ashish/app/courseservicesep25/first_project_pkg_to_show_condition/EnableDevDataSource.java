package com.ashish.app.courseservicesep25.first_project_pkg_to_show_condition;

public class EnableDevDataSource implements DataSourceConfig {
    @Override
    public void makeConnection() {
        System.out.println("Connection established to Dev(default) Database");
    }
}
