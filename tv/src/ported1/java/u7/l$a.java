package u7;

/** OverridingUtil.java */
public final class l$a implements J7.e$a {
    public l$a() {}

    public static void b(int value) {
        Object[] array = new Object[3];
        if (value == 1) {
            array[0] = "b";
            array[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
            array[2] = "equals";
            String text = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        array[0] = "a";
        array[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
        array[2] = "equals";
        String text2 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
        IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
        throw illegalArgumentException2;
    }

    public boolean a(I7.h0 item, I7.h0 item2) {
        if (item != null) {
            if (item2 != null) {
                return item.equals((Object) item2);
            }
            u7.l$a.b(1);
            return item.equals((Object) item2);
        }
        u7.l$a.b(0);
        if (item2 != null) {
            return item.equals((Object) item2);
        }
        u7.l$a.b(1);
        return item.equals((Object) item2);
    }
}
