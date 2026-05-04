package api.constants;

public class Routes {

        public static final String CREATE_PLAYLIST = "me/playlists";
        public static final String GET_PLAYLIST = "/playlists/{playlist_id}";
        public static final String UPDATE_PLAYLIST = "/playlists/{playlist_id}";

    /*
     Spotify does not have a true delete playlist endpoint.
     Old unfollow endpoint was deprecated.
     We keep this comment because the assignment says "Delete Playlist",
     but in real Spotify API, delete playlist is not a normal operation.
    */
    }
//

//package api.constants;
//
//public class Routes {
//    public static final String API = "/api";
//    public static final String TOKEN = "/token";
//    public static final String V1 = "/v1";
//    public static final String USERS = "/users";
//    public static final String PLAYLISTS = "/playlists";
//
//    // This is the one causing your 404 if it's missing "/users/{user_id}"
//    public static final String CREATE_PLAYLIST = "me" + PLAYLISTS;
//    public static final String GET_PLAYLIST = PLAYLISTS + "/{playlist_id}";
//    public static final String UPDATE_PLAYLIST = PLAYLISTS + "/{playlist_id}";
//}
