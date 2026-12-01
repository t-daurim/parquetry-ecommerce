package com.parquetry.backend;

import org.springframework.boot.SpringApplication;

public class TestParquetryBackendApplication {

	public static void main(String[] args) {
		SpringApplication.from(ParquetryBackendApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
