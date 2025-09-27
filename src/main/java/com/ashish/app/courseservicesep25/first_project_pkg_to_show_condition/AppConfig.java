package com.ashish.app.courseservicesep25.first_project_pkg_to_show_condition;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class AppConfig {


    @Bean
    @Primary
    @ConditionalOnProperty(name="prod.datasource.enabled", havingValue = "true")
    /*
    * telling spring that
    * if name -> prod.datasource.enabled with value -> true is found
    * then create or auto configure a bean of EnableProdDataSource()
    */
    public DataSourceConfig enableProdDatabase() {
        return new EnableProdDataSource();
    }

    @Bean
    @ConditionalOnMissingBean(EnableProdDataSource.class)
    /*
    * telling spring that
    * if bean of EnableProdDataSource.class is not found
    * then create a bean of EnableDevDataSource()
    */
    public DataSourceConfig enableDevDataSource() {
        return new EnableDevDataSource();
    }
}
