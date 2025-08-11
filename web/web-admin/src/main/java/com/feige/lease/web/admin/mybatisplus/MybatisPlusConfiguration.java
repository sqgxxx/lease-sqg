package com.feige.lease.web.admin.mybatisplus;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan("com.feige.lease.web.*.mapper")
public class MybatisPlusConfiguration {
}
