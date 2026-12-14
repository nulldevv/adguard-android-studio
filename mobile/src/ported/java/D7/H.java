package D7;

/** ReflectProperties.java */
public class H {
    private H() {}

    public static void a(int value) {
        Object[] array = new Object[] {"initializer", "kotlin/reflect/jvm/internal/ReflectProperties", "lazySoft"};
        String text = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
        throw illegalArgumentException;
    }

    public static D7.H$a b(Object object, t7.a item) {
        if (item != null) {
            return new D7.H$a(object, item);
        }
        D7.H.a(0);
        return new D7.H$a(object, item);
    }

    public static D7.H$a c(t7.a item) {
        if (item != null) {
            return D7.H.b((Object) null, item);
        }
        D7.H.a(1);
        return D7.H.b((Object) null, item);
    }
}
