package utils.enums;

public enum Hobby {
    READING("hobby-reading"), SPORTS("hobby-sports"), MUSIC("hobby-music");
    private final String id;

    Hobby(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}
