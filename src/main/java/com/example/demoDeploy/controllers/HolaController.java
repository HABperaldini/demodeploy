package com.example.demoDeploy.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/*
    Passos:
        - instalar Docker (https://docs.docker.com/desktop/setup/install/linux/)
        - instalar plugin Docker en Intellij
            - en Windows descargar la version AMD
            - si hay problemas, "play with docker"
        - Ejecutar "mvn clean package"
        - Crear Dockerfile en la root (mismo nivel del pom.xml)
        - buscar version Java en https://hub.docker.com/
        - ejecutar en la consola de Intellij "docker build -t springboot-app ."
        - En DockerDesktop puedo ver la imagen creada
        - Ejecutar y crear contenedor mapeando el puerto: "docker run -p 8080:8080 springboot-app"
        - En DockerDesktop puedo ver el contenedor creado
    Deploy en Render.com:
        - crear repositorio
        - Eliminar target/ en .gitignore
        - ...
        - directory = .
        - Variable de entorno PORT 8080
 */

@RestController
public class HolaController {

    @GetMapping("/saludo/{nombre}")
    public String saludo(@PathVariable String nombre) {
        return "¡Hola " + nombre + "!";
    }
}
