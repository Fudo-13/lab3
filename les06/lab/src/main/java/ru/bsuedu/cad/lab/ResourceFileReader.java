package ru.bsuedu.cad.lab;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.Scanner;

@Component
public class ResourceFileReader implements Reader {

    @Value("${products.file}")
    private String fileName;

    @Override
    public String read() {

        System.out.println("File name: " + fileName);

        System.out.println(
                "Resource: " +
                        getClass()
                                .getClassLoader()
                                .getResource(fileName)
        );

        InputStream inputStream =
                getClass()
                        .getClassLoader()
                        .getResourceAsStream(fileName);

        Scanner scanner = new Scanner(inputStream);

        StringBuilder builder = new StringBuilder();

        while (scanner.hasNextLine()) {
            builder.append(scanner.nextLine()).append("\n");
        }

        return builder.toString();
    }

    @PostConstruct
    public void init() {

        System.out.println(
                "ResourceFileReader initialized: "
                        + LocalDateTime.now()
        );
    }
}