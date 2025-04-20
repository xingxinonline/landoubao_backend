package com.landoubao.api;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.landoubao.*")
@MapperScan("com.landoubao.dao.mapper")  // 扫描 Mapper 接口
public class LandoubaoApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(LandoubaoApiApplication.class, args);
	}

}
