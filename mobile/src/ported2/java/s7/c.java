package s7;

/** KotlinReflectionNotSupportedError.kt */
public class c extends Error {
    public c() {
        super("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public c(String text) {
        super(text);
    }
}
