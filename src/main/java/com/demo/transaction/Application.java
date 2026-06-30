package com.demo.transaction;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.*;
import org.springframework.scheduling.annotation.EnableAsync;
@SpringBootApplication
@EnableAsync
public class Application{
public static void main(String[]a){SpringApplication.run(Application.class,a);}
}