package cm.savoirplus.taxonomie.controller;

import cm.savoirplus.taxonomie.dto.MatiereRequest;
import cm.savoirplus.taxonomie.dto.MatiereResponse;
import cm.savoirplus.taxonomie.service.MatiereService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MatiereController {

    private final MatiereService subjectService;

    public MatiereController(MatiereService subjectService) {
        this.subjectService = subjectService;
    }

    @GetMapping("/api/matieres")
    List<MatiereResponse> list(@RequestParam(required = false) Long systemId) {
        return subjectService.list(systemId);
    }

    /** Sous /api/admin : SecurityConfig refuse les eleves. */
    @PostMapping("/api/admin/matieres")
    @ResponseStatus(HttpStatus.CREATED)
    MatiereResponse create(@Valid @RequestBody MatiereRequest request) {
        return subjectService.create(request);
    }
}
