package Enumerable;

public enum Faculty {

    SCIENCES(1, "Ciencias"),
    ADMINISTRATIVE_SCIENCES(2, "Ciencias Administrativas"),
    CIVIL_AND_ENVIRONMENTAL(3, "Civil y Ambiental"),
    MECHANICAL(4, "Mecánica"),
    CHEMISTRY(5, "Química"),
    SYSTEMS(6, "Sistemas");

    private final int value;
    private final String displayName;

    Faculty(int value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static Faculty fromValue(int value) throws Exception {
        for (Faculty fa : values()) {
            if (fa.value == value) {
                return fa;
            }
        }
        throw new Exception("Facultad no encontrada");
    }
}
