package cm.savoirplus.visionnage.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import cm.savoirplus.commun.erreur.RessourceIntrouvableException;
import cm.savoirplus.visionnage.dto.WatchProgressRequest;
import cm.savoirplus.visionnage.dto.WatchProgressResponse;
import cm.savoirplus.visionnage.entity.WatchProgress;
import cm.savoirplus.visionnage.entity.WatchProgressId;
import cm.savoirplus.visionnage.repository.WatchProgressRepository;
import cm.savoirplus.visionnage.repository.WatchedLesson;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/** Teste les regles sans base de donnees. La lecon de test dure 100 secondes. */
@ExtendWith(MockitoExtension.class)
class WatchProgressServiceImplTest {

    private static final String EMAIL = "awa@test.cm";
    private static final WatchProgressId ID = new WatchProgressId(2L, 4L);

    @Mock
    private WatchProgressRepository progressRepository;
    @InjectMocks
    private WatchProgressServiceImpl service;

    @Test
    void startsAtTheBeginningWithoutProgress() {
        prepareLesson(null);

        assertThat(service.get(4L, EMAIL)).isEqualTo(new WatchProgressResponse(0, false));
    }

    @Test
    void resumesWhereTheStudentStopped() {
        prepareLesson(progress(42, false));

        assertThat(service.get(4L, EMAIL)).isEqualTo(new WatchProgressResponse(42, false));
    }

    @Test
    void hasNothingToResumeAtTheEnd() {
        prepareLesson(progress(100, true));

        assertThat(service.get(4L, EMAIL)).isEqualTo(new WatchProgressResponse(0, true));
    }

    @Test
    void savesAFirstPosition() {
        prepareLesson(null);

        service.save(4L, new WatchProgressRequest(30, false), EMAIL);

        WatchProgress saved = savedProgress();
        assertThat(saved.getId()).isEqualTo(ID);
        assertThat(saved.getPositionSeconds()).isEqualTo(30);
        assertThat(saved.isCompleted()).isFalse();
        assertThat(saved.getLastAccessAt()).isNotNull();
    }

    @Test
    void neverGoesBeyondTheLessonDuration() {
        prepareLesson(null);

        service.save(4L, new WatchProgressRequest(9999, false), EMAIL);

        assertThat(savedProgress().getPositionSeconds()).isEqualTo(100);
    }

    @Test
    void movesACompletedVideoToTheEnd() {
        prepareLesson(progress(60, false));

        // Le fichier peut etre un peu plus court que la duree saisie pour la lecon.
        service.save(4L, new WatchProgressRequest(98, true), EMAIL);

        WatchProgress saved = savedProgress();
        assertThat(saved.getPositionSeconds()).isEqualTo(100);
        assertThat(saved.isCompleted()).isTrue();
    }

    @Test
    void staysCompletedWhenWatchedAgain() {
        prepareLesson(progress(100, true));

        service.save(4L, new WatchProgressRequest(10, false), EMAIL);

        WatchProgress saved = savedProgress();
        assertThat(saved.getPositionSeconds()).isEqualTo(10);
        assertThat(saved.isCompleted()).isTrue();
    }

    @Test
    void rejectsAnInaccessibleLesson() {
        when(progressRepository.findWatchedLesson(4L, EMAIL)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.get(4L, EMAIL)).isInstanceOf(RessourceIntrouvableException.class);
        assertThatThrownBy(() -> service.save(4L, new WatchProgressRequest(1, false), EMAIL))
                .isInstanceOf(RessourceIntrouvableException.class);
        verify(progressRepository, never()).save(any());
    }

    private void prepareLesson(WatchProgress existing) {
        when(progressRepository.findWatchedLesson(4L, EMAIL)).thenReturn(Optional.of(new WatchedLesson() {
            @Override
            public Long getStudentId() {
                return ID.studentId();
            }

            @Override
            public Integer getDurationSeconds() {
                return 100;
            }
        }));
        when(progressRepository.findById(ID)).thenReturn(Optional.ofNullable(existing));
    }

    private WatchProgress savedProgress() {
        ArgumentCaptor<WatchProgress> saved = ArgumentCaptor.forClass(WatchProgress.class);
        verify(progressRepository).save(saved.capture());
        return saved.getValue();
    }

    private static WatchProgress progress(int position, boolean completed) {
        WatchProgress progress = new WatchProgress(ID);
        progress.update(position, completed);
        return progress;
    }
}
