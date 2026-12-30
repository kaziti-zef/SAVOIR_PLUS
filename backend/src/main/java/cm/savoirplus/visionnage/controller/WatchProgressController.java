package cm.savoirplus.visionnage.controller;

import cm.savoirplus.visionnage.dto.WatchProgressRequest;
import cm.savoirplus.visionnage.dto.WatchProgressResponse;
import cm.savoirplus.visionnage.service.WatchProgressService;
import jakarta.validation.Valid;
import java.security.Principal;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** Reserve aux eleves par SecurityConfig. L'eleve est celui qui est connecte, jamais une valeur du front. */
@RestController
public class WatchProgressController {

    private final WatchProgressService watchProgressService;

    public WatchProgressController(WatchProgressService watchProgressService) {
        this.watchProgressService = watchProgressService;
    }

    @GetMapping("/api/lecons/{lessonId}/visionnage")
    WatchProgressResponse get(@PathVariable Long lessonId, Principal student) {
        return watchProgressService.get(lessonId, student.getName());
    }

    @PutMapping("/api/lecons/{lessonId}/visionnage")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void save(@PathVariable Long lessonId, @Valid @RequestBody WatchProgressRequest request, Principal student) {
        watchProgressService.save(lessonId, request, student.getName());
    }
}
