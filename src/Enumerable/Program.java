package Enumerable;

public enum Program {

    CS_ENGINEERING(1, "Ing. Computación"),
    SOFTWARE_ENGINEERING(2, "Ing. Software"),
    SYSTEMS_ENGINEERING(3, "Ing. Sistemas"),
    DATA_SCIENCE_ENGINEERING(4, "Ing. Ciencia de Datos"),
    CHEMICAL_ENGINEERING(5, "Ing. Química"),
    AGROINDUSTRY_ENGINEERING(6, "Ing. Agroindustria"),
    MECHANICAL_ENGINEERING(7, "Ing. Mecánica"),
    MECHATRONICS_ENGINEERING(8, "Ing. Mecatrónica"),
    MATERIAL_ENGINEERING(9, "Ing. Materiales"),
    CIVIL_ENGINEERING(10, "Ing. Civil"),
    ENVIRONMENTAL_ENGINEERING(11, "Ing. Ambiental"),
    MATHEMATICS(12, "Matemática"),
    PHYSICS(13, "Física"),
    ECONOMICS(14, "Economía"),
    BUSINESS_ADMINISTRATION(15, "Administración de Empresas");

    private final int value;
    private final String displayName;

    Program(int value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }

    public static Program fromValue(int value) throws Exception {
        for (Program p : values()) {
            if (p.value == value) {
                return p;
            }
        }
        throw new Exception("Programa no encontrado");
    }
}
