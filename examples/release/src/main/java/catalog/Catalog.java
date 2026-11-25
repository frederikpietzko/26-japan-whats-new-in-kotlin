package catalog;

import org.jetbrains.annotations.Unmodifiable;

import java.util.List;

public class Catalog {
    public static @Unmodifiable List<String> products() {
        return List.of("Kotlin", "Ktor", "Exposed");
    }
}
