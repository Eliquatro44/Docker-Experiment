package dev.Eliquatro.Docker_introducao;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class Controller {

    @GetMapping
    public String mensagem()
    {
        return  "Essa é uma aplicação Docker";
    }
}
