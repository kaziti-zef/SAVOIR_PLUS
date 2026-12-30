package cm.savoirplus.visionnage.service.impl;

import cm.savoirplus.commun.erreur.RessourceIntrouvableException;
import cm.savoirplus.visionnage.dto.WatchProgressRequest;
import cm.savoirplus.visionnage.dto.WatchProgressResponse;
import cm.savoirplus.visionnage.entity.WatchProgress;
import cm.savoirplus.visionnage.entity.WatchProgressId;
import cm.savoirplus.visionnage.repository.WatchProgressRepository;
import cm.savoirplus.visionnage.repository.WatchedLesson;
import cm.savoirplus.visionnage.service.WatchProgressService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WatchProgressServiceImpl implements WatchProgressService {

    private final WatchProgressRepository progressRepository;

    public WatchProgressServiceImpl(WatchProgressRepository progressRepository) {
        this.progressRepository = progressRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public WatchProgressResponse get(Long lessonId, String studentEmail) {
        WatchedLesson lesson = findLesson(lessonId, studentEmail);
        return progressRepository.findById(new WatchProgressId(lesson.getStudentId(), lessonId))
                .map(p -> new WatchProgressResponse(resumePosition(p, lesson), p.isCompleted()))
                .orElse(new WatchProgressResponse(0, false));
    }

    @Override
    @Transactional
    public void save(Long lessonId, WatchProgressRequest request, String studentEmail) {
        WatchedLesson lesson = findLesson(lessonId, studentEmail);
        WatchProgressId id = new WatchProgressId(lesson.getStudentId(), lessonId);
        WatchProgress progress = progressRepository.findById(id).orElseGet(() -> new WatchProgress(id));

        int position = request.completed()
                ? lesson.getDurationSeconds()
                : Math.min(request.positionSeconds(), lesson.getDurationSeconds());
        progress.update(position, request.completed());
        progressRepository.save(progress);
    }

    /** Arrivee a la fin, la video repart du debut. */
    private static int resumePosition(WatchProgress progress, WatchedLesson lesson) {
        int position = progress.getPositionSeconds();
        return position < lesson.getDurationSeconds() ? position : 0;
    }

    /** Meme reponse pour une lecon absente, en brouillon ou d'une autre classe : on ne revele rien. */
    private WatchedLesson findLesson(Long lessonId, String studentEmail) {
        return progressRepository.findWatchedLesson(lessonId, studentEmail)
                .orElseThrow(() -> new RessourceIntrouvableException("Cette leçon n'existe pas."));
    }
}
