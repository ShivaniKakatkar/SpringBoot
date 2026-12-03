package com.filtersDemo.configuration;

import com.filtersDemo.filters.DummyFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {

    @Bean
    public FilterRegistrationBean<DummyFilter> getDummyFilterBeen(){

        FilterRegistrationBean<DummyFilter> registrationBean =
                new FilterRegistrationBean<>();
        registrationBean.setFilter(new DummyFilter());

        //registrationBean.setOrder();

        //filter will be applied for only endpoints starting with /api/... and /admin/...
        registrationBean.addUrlPatterns("/api/*");

        return registrationBean;
    }
}
