package model;

public enum TypZamestnance {
    DATA_ANALYTIK,
    BEZPECNOSTNI_SPECIALISTA;
    
    @Override
    public String toString() {
        return switch (this) {
            case DATA_ANALYTIK -> "Data analytik";
            case BEZPECNOSTNI_SPECIALISTA -> "Bezpecnostni specialista";
        };
    }
}

