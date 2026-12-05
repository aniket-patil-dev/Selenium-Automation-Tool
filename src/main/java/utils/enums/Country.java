package utils.enums;

public enum Country {
    INDIA("India"), UNITED_STATES("United States"), UNITED_KINGDOM("United Kingdom"), GERMANY("Germany");
    private final String label;

    Country(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
