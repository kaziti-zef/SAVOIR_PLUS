package cm.savoirplus.visionnage.service;

import cm.savoirplus.visionnage.dto.WatchProgressRequest;
import cm.savoirplus.visionnage.dto.WatchProgressResponse;

public interface WatchProgressService {

    /** L'endroit ou l'eleve peut reprendre la video de cette lecon. */
    WatchProgressResponse get(Long lessonId, String studentEmail);

    void save(Long lessonId, WatchProgressRequest request, String studentEmail);
}
