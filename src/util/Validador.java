package util;

import java.util.regex.Pattern;

public class Validador {

    public static boolean validarEmail(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return email != null && Pattern.matches(regex, email);
    }

    public static boolean validarCarnet(String carnet) {
        return carnet != null && carnet.matches("[0-9]{8}");
    }

    public static boolean validarTelefono(String telefono) {
        return telefono != null && telefono.matches("[0-9-+() ]+");
    }
}