package MusicPlayer.strategies;
import MusicPlayer.models.song;
import MusicPlayer.models.playlist;

public interface PlayStrategy {
    public void setPlaylist(playlist pl);
    public song next();
    public boolean hasNext();
    public song previous();
    public boolean hasPrevious();
    public void addToNext(song s);
}
