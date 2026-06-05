package com.todo.todolist.config;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.Paths;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenApi() {
        return new OpenAPI()
                .info(
                        new Info()
                                .title("TODO List API")
                                .version("v1")
                                .description("A simple Todo List API for managing tasks")
                                .contact(
                                        new Contact()
                                                .name("Todo List API")
                                                .email("prashanth.narasapur@cognizant.com")
                                )
                )
                .servers(List.of(
                        new Server().url("http://localhost:8080")
                ));
    }

    @Bean
    public OpenApiCustomizer operationOrderCustomizer() {
        return openApi -> {
            Map<String, PathItem> paths = openApi.getPaths();

            if (paths != null) {

                Map<String, PathItem> ordered = new LinkedHashMap<>();

                ordered.put("/todolist/api/v1/user/add-list",
                        paths.get("/todolist/api/v1/user/add-list"));

                ordered.put("/todolist/api/v1/user/list/all",
                        paths.get("/todolist/api/v1/user/list/all"));

                ordered.put("/todolist/api/v1/user/list/{taskName}",
                        paths.get("/todolist/api/v1/user/list/{taskName}"));

                ordered.put("/todolist/api/v1/user/update/{taskName}",
                        paths.get("/todolist/api/v1/user/update/{taskName}"));

                ordered.put("/",
                        paths.get("/"));

                Paths newPaths = new Paths();
                ordered.forEach(newPaths::addPathItem);

                openApi.setPaths(newPaths);
            }
        };
    }
}