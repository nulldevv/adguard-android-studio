package J7;

/** SourceElement.java */
public final class b0$a implements J7.b0 {
    public b0$a() {}

    public static void d(int value) {
        Object[] array = new Object[] {"kotlin/reflect/jvm/internal/impl/descriptors/SourceElement$1", "getContainingFile"};
        String text = String.format("@NotNull method %s.%s must not return null", array);
        IllegalStateException illegalStateException = new IllegalStateException(text);
        throw illegalStateException;
    }

    public J7.c0 a() {
        J7.c0 item = J7.c0.a;
        if (item != null) {
            return item;
        }
        J7.b0$a.d(0);
        return item;
    }

    public String toString() {
        return "NO_SOURCE";
    }
}
