package cm.savoirplus.visionnage.repository;

/** Ce qu'il faut savoir de l'eleve et de la lecon pour suivre la lecture. */
public interface WatchedLesson {

    Long getStudentId();

    Integer getDurationSeconds();
}
