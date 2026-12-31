package com.selectquery;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

@Configuration
@ComponentScan(basePackages = {"com.selectquery"})
public class JavaConfig {
    @Bean("ds")
    public DataSource getData(){
        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
        ds.setUrl("jdbc:mysql://localhost:3306/springjdbc");
        ds.setUsername("root");
        ds.setPassword("root@2006");
        return ds;
    }

    @Bean("jdbcTemplate")
    public JdbcTemplate getJdbcTemplate(){
        JdbcTemplate jdbcTemplate = new JdbcTemplate();
        jdbcTemplate.setDataSource(getData());
        return jdbcTemplate;
    }

//    If not using @Autowired Then use this ↓

//    @Bean("libraryDao")
//    public LibraryDao libraryDao(){
//        LibraryDaoImpl ldi = new LibraryDaoImpl();
//        ldi.setJdbcTemplate(getJdbcTemplate());
//        return ldi;
//    }
}
