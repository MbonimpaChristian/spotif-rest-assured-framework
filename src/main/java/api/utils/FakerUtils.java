package api.utils;

import com.github.javafaker.Faker;

public class FakerUtils {

    private static final Faker faker = new Faker();

    public static String generatePlaylistName() {
        return "Playlist " + faker.number().digits(5);
    }

    public static String generatePlaylistDescription() {
        return "This playlist was created by REST Assured automation " + faker.number().digits(5);
    }
}