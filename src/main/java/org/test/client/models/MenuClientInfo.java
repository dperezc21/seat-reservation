package org.test.client.models;

public enum MenuClientInfo {
    ID("Numero de Identificacion: "),
    NAME("Nombre: "),
    LAST_NAME("Apellido: ");

    private final String value;

    MenuClientInfo(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
