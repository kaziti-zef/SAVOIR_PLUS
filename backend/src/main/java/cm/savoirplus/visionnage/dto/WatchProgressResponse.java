package cm.savoirplus.visionnage.dto;

/** positionSeconds : l'endroit ou reprendre, ou 0 s'il n'y a rien a reprendre. */
public record WatchProgressResponse(int positionSeconds, boolean completed) {
}
