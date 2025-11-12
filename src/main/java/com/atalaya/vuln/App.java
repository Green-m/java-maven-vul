package com.atalaya.vuln;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.alibaba.fastjson.JSON;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class App {
    private static final Logger LOG = LogManager.getLogger(App.class);

    public static void main(String[] args) throws Exception {
        LOG.info("demo log4j invocation");

        String payload = "{\"name\":\"atalaya\"}";
        JSON.parseObject(payload);

        ObjectMapper mapper = new ObjectMapper();
        mapper.readTree(payload);

        SpringApplication.run(App.class, args);
    }
}
