package doc_demo.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
public class HelloController {
    @GetMapping("/message")
    public String hello(){
        return "hello world";
    }
}
