package cm.savoirplus.taxonomie.controller;

import cm.savoirplus.taxonomie.dto.ClasseResponse;
import cm.savoirplus.taxonomie.service.ClasseService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClasseController {

    private final ClasseService classeService;

    public ClasseController(ClasseService classeService) {
        this.classeService = classeService;
    }

    @GetMapping("/api/classes")
    List<ClasseResponse> lister() {
        return classeService.lister();
    }
}