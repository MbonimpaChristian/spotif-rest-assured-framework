package api.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Playlist {

    private String name;
    private String description;

    @JsonProperty("public")
    private Boolean publicValue;

    public Playlist() {
    }

    public Playlist(String name, String description, Boolean publicValue) {
        this.name = name;
        this.description = description;
        this.publicValue = publicValue;
    }

    public String getName() {
        return name;
    }

    public Playlist setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public Playlist setDescription(String description) {
        this.description = description;
        return this;
    }

    public Boolean getPublicValue() {
        return publicValue;
    }

    public Playlist setPublicValue(Boolean publicValue) {
        this.publicValue = publicValue;
        return this;
    }
}