package MusicPlayer.managers;

import MusicPlayer.models.playlist;
import MusicPlayer.models.song;

import java.util.HashMap;
import java.util.Map;

public class PlaylistManager {
    private static PlaylistManager instance = null;
    private Map<String, playlist> playlists;

    private PlaylistManager() {
        playlists = new HashMap<>();
    }

    public static synchronized PlaylistManager getInstance() {
        if (instance == null) {
            instance = new PlaylistManager();
        }
        return instance;
    }

    public void createPlaylist(String name) {
        if (playlists.containsKey(name)) {
            throw new RuntimeException("Playlist \"" + name + "\" already exists.");
        }
        playlists.put(name, new playlist(name));
    }

    public void addSongToPlaylist(String playlistName, song song) {
        if (!playlists.containsKey(playlistName)) {
            throw new RuntimeException("Playlist \"" + playlistName + "\" not found.");
        }
        playlists.get(playlistName).addSong(song);
    }

    public playlist getPlaylist(String name) {
        if (!playlists.containsKey(name)) {
            throw new RuntimeException("Playlist \"" + name + "\" not found.");
        }
        return playlists.get(name);
    }
}
