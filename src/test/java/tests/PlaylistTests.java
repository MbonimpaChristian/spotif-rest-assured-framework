package tests;

import api.applicationApi.PlaylistApi;
import api.constants.StatusCode;
import api.models.Playlist;
import api.utils.FakerUtils;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class PlaylistTests {

    @Test
    public void shouldCreatePlaylist() {

        Playlist playlist = new Playlist()
                .setName(FakerUtils.generatePlaylistName())
                .setDescription(FakerUtils.generatePlaylistDescription())
                .setPublicValue(false);

        Response response = PlaylistApi.createPlaylist(playlist);

        assertThat(response.statusCode(), equalTo(StatusCode.CREATED.code));
        assertThat(response.path("name"), equalTo(playlist.getName()));
        assertThat(response.path("description"), equalTo(playlist.getDescription()));
        assertThat(response.path("id"), notNullValue());
    }

    @Test
    public void shouldGetPlaylist() {

        Playlist playlist = new Playlist()
                .setName(FakerUtils.generatePlaylistName())
                .setDescription(FakerUtils.generatePlaylistDescription())
                .setPublicValue(false);

        Response createResponse = PlaylistApi.createPlaylist(playlist);

        assertThat(createResponse.statusCode(), equalTo(StatusCode.CREATED.code));

        String playlistId = createResponse.path("id");

        Response getResponse = PlaylistApi.getPlaylist(playlistId);

        assertThat(getResponse.statusCode(), equalTo(StatusCode.SUCCESS.code));
        assertThat(getResponse.path("id"), equalTo(playlistId));
        assertThat(getResponse.path("name"), equalTo(playlist.getName()));
    }

    @Test
    public void shouldUpdatePlaylist() {

        Playlist playlist = new Playlist()
                .setName(FakerUtils.generatePlaylistName())
                .setDescription(FakerUtils.generatePlaylistDescription())
                .setPublicValue(false);

        Response createResponse = PlaylistApi.createPlaylist(playlist);

        assertThat(createResponse.statusCode(), equalTo(StatusCode.CREATED.code));

        String playlistId = createResponse.path("id");

        Playlist updatedPlaylist = new Playlist()
                .setName("Updated " + FakerUtils.generatePlaylistName())
                .setDescription("Updated description from automation")
                .setPublicValue(false);

        Response updateResponse = PlaylistApi.updatePlaylist(playlistId, updatedPlaylist);

        assertThat(updateResponse.statusCode(), equalTo(StatusCode.NO_CONTENT.code));

        Response getResponse = PlaylistApi.getPlaylist(playlistId);

        assertThat(getResponse.statusCode(), equalTo(StatusCode.SUCCESS.code));
        assertThat(getResponse.path("name"), equalTo(updatedPlaylist.getName()));
        assertThat(getResponse.path("description"), equalTo(updatedPlaylist.getDescription()));
    }
}