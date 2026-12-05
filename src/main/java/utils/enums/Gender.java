package utils.enums;

public enum Gender {
    MALE("gender-male"), FEMALE("gender-female"), OTHER("gender-other");
    private final String id;

    Gender(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}
