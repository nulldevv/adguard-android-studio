package L6;

/** ReflectProperties.java */
public class H {
    private H() {}

    public static void a(int value) {
        Object[] array = new Object[] {"initializer", "kotlin/reflect/jvm/internal/ReflectProperties", "lazySoft"};
        String text = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
        throw illegalArgumentException;
    }

    public static L6.H$a b(B6.a item) {
        if (item != null) {
            return L6.H.c((Object) null, item);
        }
        L6.H.a(1);
        return L6.H.c((Object) null, item);
    }

    public static L6.H$a c(Object object, B6.a item) {
        if (item != null) {
            return new L6.H$a(object, item);
        }
        L6.H.a(0);
        return new L6.H$a(object, item);
    }
}
