package utils.enums;

public enum Department {
    ENGINEERING("Engineering"), QA("QA"), HR("HR"), SALES("Sales"), FINANCE("finance");

    private String label;

    Department (String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public static Department fromLabel(String label) {
        for (Department d: values()) {
            if(d.label.equals(label)) {
                return d;
            }
        }

        throw new IllegalArgumentException("Unknown department: " + label);
    }
}
