package band.kessoku.okologistik.utils;

import java.util.Arrays;
import java.util.stream.Collectors;

public final class NameUtils {

    public static String regNameToLocalizedName(String... args) {
        return snakeCaseToReadable(String.join("_", args));
    }

    public static String refNameToLocalizedName(String refName) {
        return snakeCaseToReadable(constantNameToSnakeCase(refName));
    }

    private static String snakeCaseToReadable(String input) {
        return Arrays.stream(input.split("_"))
                .map(s -> s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase())
                .collect(Collectors.joining(" "));
    }

    private static String readableToSnakeCase(String input) {
        return input
                .replaceAll("([A-Z]+)([A-Z][a-z])", "$1_$2")
                .replaceAll("([a-z0-9])([A-Z])", "$1_$2")
                .toLowerCase();
    }

    private static String constantNameToSnakeCase(String input) {
        return input.toLowerCase();
    }

    private static String snakeCaseToConstantName(String input) {
        return input.toUpperCase();
    }

}
